package com.smartwaste.tracking.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.tracking.dto.request.CreateLocationRequest;
import com.smartwaste.tracking.dto.response.LocationResponse;
import com.smartwaste.tracking.dto.response.PageResponse;
import com.smartwaste.tracking.entity.VehicleLocation;
import com.smartwaste.tracking.exception.ResourceNotFoundException;
import com.smartwaste.tracking.geofence.GeofenceDetector;
import com.smartwaste.tracking.kafka.mapper.VehicleLocationEventMapper;
import com.smartwaste.tracking.kafka.producer.VehicleLocationEventProducer;
import com.smartwaste.tracking.mapper.VehicleLocationMapper;
import com.smartwaste.tracking.repository.VehicleLocationRepository;
import com.smartwaste.tracking.route.RouteCache;
import com.smartwaste.tracking.route.model.RouteData;
import com.smartwaste.tracking.service.TrackingService;
import com.smartwaste.tracking.websocket.LocationWebSocketPublisher;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TrackingServiceImpl implements TrackingService {

    private final VehicleLocationRepository repository;
    private final VehicleLocationMapper mapper;
    private final VehicleLocationEventMapper eventMapper;
    private final VehicleLocationEventProducer producer;
    private final LocationWebSocketPublisher locationWebSocketPublisher;
    private final GeofenceDetector geofenceDetector;
    private final RouteCache routeCache;

    @Override
    public LocationResponse updateLocation(
            CreateLocationRequest request) {

        VehicleLocation entity =
                mapper.toEntity(request);

        entity.setLocationTime(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());

        VehicleLocation saved =
                repository.save(entity);

        // Geofence ENTER / EXIT detection
        geofenceDetector.detect(
                saved.getVehicleId(),
                saved.getLatitude(),
                saved.getLongitude()
        );

        producer.publishLocationEvent(
                eventMapper.toEvent(
                        saved,
                        EventType.LOCATION_UPDATED
                )
        );

        LocationResponse response =
                mapper.toResponse(saved);

        locationWebSocketPublisher.publishLocation(response);

        return response;
    }

    @Override
    public LocationResponse getCurrentLocation(
            UUID vehicleId) {

        VehicleLocation location =
                repository
                        .findTopByVehicleIdOrderByLocationTimeDesc(
                                vehicleId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Location not found for vehicle: "
                                                + vehicleId));

        return mapper.toResponse(location);
    }

    @Override
    public PageResponse<LocationResponse> getLocationHistory(
            UUID vehicleId,
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(
                                Sort.Direction.DESC,
                                "locationTime"
                        )
                );

        Page<VehicleLocation> locationPage =
                repository.findByVehicleId(
                        vehicleId,
                        pageable
                );

        List<LocationResponse> content =
                locationPage.getContent()
                        .stream()
                        .map(mapper::toResponse)
                        .toList();

        return PageResponse.<LocationResponse>builder()
                .content(content)
                .page(locationPage.getNumber())
                .size(locationPage.getSize())
                .totalElements(locationPage.getTotalElements())
                .totalPages(locationPage.getTotalPages())
                .first(locationPage.isFirst())
                .last(locationPage.isLast())
                .build();
    }

    @Override
    public PageResponse<LocationResponse> getCurrentLocationsByArea(
            UUID areaId) {

        List<RouteData> routes =
                routeCache.findByAreaId(areaId);

        List<LocationResponse> locations =
                routes.stream()
                        .map(RouteData::getAssignedVehicleId)
                        .filter(vehicleId -> vehicleId != null)
                        .distinct()
                        .map(this::findCurrentLocation)
                        .flatMap(java.util.Optional::stream)
                        .toList();

        return PageResponse.<LocationResponse>builder()
                .content(locations)
                .page(0)
                .size(locations.size())
                .totalElements(locations.size())
                .totalPages(locations.isEmpty() ? 0 : 1)
                .first(true)
                .last(true)
                .build();
    }

    private java.util.Optional<LocationResponse> findCurrentLocation(
            UUID vehicleId) {

        return repository
                .findTopByVehicleIdOrderByLocationTimeDesc(vehicleId)
                .map(mapper::toResponse);
    }
}