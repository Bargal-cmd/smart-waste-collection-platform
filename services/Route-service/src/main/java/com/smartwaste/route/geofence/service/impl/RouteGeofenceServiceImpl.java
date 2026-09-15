package com.smartwaste.route.geofence.service.impl;

import com.smartwaste.route.geofence.entity.Geofence;
import com.smartwaste.route.geofence.entity.RouteGeofence;
import com.smartwaste.route.geofence.repository.GeofenceRepository;
import com.smartwaste.route.geofence.repository.RouteGeofenceRepository;
import com.smartwaste.route.geofence.service.RouteGeofenceService;
import com.smartwaste.route.repository.RouteRepository;
import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.geofence.RouteGeofenceEvent;
import com.smartwaste.route.entity.Route;
import com.smartwaste.route.exception.DuplicateResourceException;
import com.smartwaste.route.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartwaste.route.geofence.kafka.RouteGeofenceEventProducer;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class RouteGeofenceServiceImpl implements RouteGeofenceService {

    private final RouteRepository routeRepository;
    private final GeofenceRepository geofenceRepository;
    private final RouteGeofenceRepository routeGeofenceRepository;
    private final RouteGeofenceEventProducer producer;

    @Override
    public void assignGeofenceToRoute(
            UUID routeId,
            UUID geofenceId
    ) {

        Route route = routeRepository.findById(routeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Route not found with id: " + routeId
                        )
                );

        Geofence geofence = geofenceRepository.findById(geofenceId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Geofence not found with id: " + geofenceId
                        )
                );

        if (routeGeofenceRepository
                .existsByRouteIdAndGeofenceId(routeId, geofenceId)) {

            throw new DuplicateResourceException(
                    "Geofence is already assigned to this route"
            );
        }

        RouteGeofence routeGeofence = RouteGeofence.builder()
                .routeId(route.getId())
                .geofenceId(geofence.getId())
                .build();

        routeGeofenceRepository.save(routeGeofence);
        
        producer.publish(
                RouteGeofenceEvent.builder()
                        .routeId(routeId)
                        .geofenceId(geofenceId)
                        .eventType(EventType.ASSIGNED)
                        .eventTime(LocalDateTime.now())
                        .build()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<Geofence> getGeofencesByRouteId(
            UUID routeId
    ) {

        if (!routeRepository.existsById(routeId)) {
            throw new ResourceNotFoundException(
                    "Route not found with id: " + routeId
            );
        }

        List<RouteGeofence> associations =
                routeGeofenceRepository.findByRouteId(routeId);

        return associations.stream()
                .map(RouteGeofence::getGeofenceId)
                .map(geofenceId ->
                        geofenceRepository.findById(geofenceId)
                                .orElseThrow(() ->
                                        new ResourceNotFoundException(
                                                "Geofence not found with id: "
                                                        + geofenceId
                                        )
                                )
                )
                .toList();
    }

    @Override
    public void removeGeofenceFromRoute(
            UUID routeId,
            UUID geofenceId
    ) {

        if (!routeRepository.existsById(routeId)) {
            throw new ResourceNotFoundException(
                    "Route not found with id: " + routeId
            );
        }

        if (!geofenceRepository.existsById(geofenceId)) {
            throw new ResourceNotFoundException(
                    "Geofence not found with id: " + geofenceId
            );
        }

        if (!routeGeofenceRepository
                .existsByRouteIdAndGeofenceId(routeId, geofenceId)) {

            throw new ResourceNotFoundException(
                    "Geofence is not assigned to this route"
            );
        }

        routeGeofenceRepository.deleteByRouteIdAndGeofenceId(
                routeId,
                geofenceId
        );
        producer.publish(
                RouteGeofenceEvent.builder()
                        .routeId(routeId)
                        .geofenceId(geofenceId)
                        .eventType(EventType.UNASSIGNED)
                        .eventTime(LocalDateTime.now())
                        .build()
        );
    }
}