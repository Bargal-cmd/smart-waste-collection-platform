package com.smartwaste.route.geofence.service.impl;

import com.smartwaste.route.dto.response.PageResponse;
import com.smartwaste.route.exception.ResourceNotFoundException;
import com.smartwaste.route.geofence.dto.CreateGeofenceRequest;
import com.smartwaste.route.geofence.dto.GeofenceResponse;
import com.smartwaste.route.geofence.dto.UpdateGeofenceRequest;
import com.smartwaste.route.geofence.entity.Geofence;
import com.smartwaste.route.geofence.repository.GeofenceRepository;
import com.smartwaste.route.geofence.service.GeofenceService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class GeofenceServiceImpl implements GeofenceService {

    private final GeofenceRepository geofenceRepository;

    @Override
    public GeofenceResponse createGeofence(CreateGeofenceRequest request) {

        LocalDateTime now = LocalDateTime.now();

        Geofence geofence = Geofence.builder()
                .name(request.getName())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .radius(request.getRadius())
                .active(true)
                .createdAt(now)
                .updatedAt(now)
                .build();

        Geofence saved = geofenceRepository.save(geofence);

        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public GeofenceResponse getGeofenceById(UUID id) {

        Geofence geofence = geofenceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Geofence not found: " + id));

        return toResponse(geofence);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<GeofenceResponse> getAllGeofences(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Geofence> geofencePage =
                geofenceRepository.findAll(pageable);

        return PageResponse.<GeofenceResponse>builder()
                .content(
                        geofencePage.getContent()
                                .stream()
                                .map(this::toResponse)
                                .toList()
                )
                .page(geofencePage.getNumber())
                .size(geofencePage.getSize())
                .totalElements(geofencePage.getTotalElements())
                .totalPages(geofencePage.getTotalPages())
                .first(geofencePage.isFirst())
                .last(geofencePage.isLast())
                .build();
    }

    @Override
    public GeofenceResponse updateGeofence(
            UUID id,
            UpdateGeofenceRequest request) {

        Geofence geofence = geofenceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Geofence not found: " + id));

        geofence.setName(request.getName());
        geofence.setLatitude(request.getLatitude());
        geofence.setLongitude(request.getLongitude());
        geofence.setRadius(request.getRadius());
        geofence.setActive(request.getActive());
        geofence.setUpdatedAt(LocalDateTime.now());

        Geofence updated = geofenceRepository.save(geofence);

        return toResponse(updated);
    }

    @Override
    public void deleteGeofence(UUID id) {

        if (!geofenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Geofence not found: " + id);
        }

        geofenceRepository.deleteById(id);
    }

    private GeofenceResponse toResponse(Geofence geofence) {

        return GeofenceResponse.builder()
                .id(geofence.getId())
                .name(geofence.getName())
                .latitude(geofence.getLatitude())
                .longitude(geofence.getLongitude())
                .radius(geofence.getRadius())
                .active(geofence.getActive())
                .createdAt(geofence.getCreatedAt())
                .updatedAt(geofence.getUpdatedAt())
                .build();
    }
}