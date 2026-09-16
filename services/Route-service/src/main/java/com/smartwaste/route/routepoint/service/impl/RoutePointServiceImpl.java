package com.smartwaste.route.routepoint.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.RoutePointEvent;
import com.smartwaste.route.exception.ResourceNotFoundException;
import com.smartwaste.route.repository.RouteRepository;
import com.smartwaste.route.routepoint.dto.CreateRoutePointRequest;
import com.smartwaste.route.routepoint.dto.RoutePointResponse;
import com.smartwaste.route.routepoint.entity.RoutePoint;
import com.smartwaste.route.routepoint.kafka.RoutePointEventProducer;
import com.smartwaste.route.routepoint.repository.RoutePointRepository;
import com.smartwaste.route.routepoint.service.RoutePointService;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
@Transactional
public class RoutePointServiceImpl implements RoutePointService {

    private final RoutePointRepository repository;
    private final RouteRepository routeRepository;
    private final RoutePointEventProducer eventProducer;

    @Override
    public RoutePointResponse addPoint(
            UUID routeId,
            CreateRoutePointRequest request) {

        routeRepository.findById(routeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Route not found : " + routeId
                        ));

        RoutePoint point = RoutePoint.builder()
                .routeId(routeId)
                .sequence(request.getSequence())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .build();

        RoutePoint saved = repository.save(point);

        RoutePointEvent event = RoutePointEvent.builder()
                .pointId(saved.getId())
                .routeId(saved.getRouteId())
                .sequence(saved.getSequence())
                .latitude(saved.getLatitude())
                .longitude(saved.getLongitude())
                .eventType(EventType.ROUTE_POINT_CREATED)
                .build();

        eventProducer.publish(event);

        return toResponse(saved);

    }

    @Override
    @Transactional(readOnly = true)
    public List<RoutePointResponse> getRoutePoints(
            UUID routeId) {

        routeRepository.findById(routeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Route not found : " + routeId
                        ));

        return repository
                .findByRouteIdOrderBySequenceAsc(routeId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public void deletePoint(UUID pointId) {

        RoutePoint point = repository.findById(pointId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Route point not found : " + pointId
                        ));
        RoutePoint saved = repository.save(point);
        RoutePointEvent event = RoutePointEvent.builder()
                .pointId(point.getId())
                .routeId(point.getRouteId())
                .sequence(point.getSequence())
                .latitude(point.getLatitude())
                .longitude(point.getLongitude())
                .eventType(EventType.ROUTE_POINT_DELETED)
                .build();

        eventProducer.publish(event);

        repository.delete(point);
    }

    private RoutePointResponse toResponse(RoutePoint point) {

        return RoutePointResponse.builder()
                .id(point.getId())
                .routeId(point.getRouteId())
                .sequence(point.getSequence())
                .latitude(point.getLatitude())
                .longitude(point.getLongitude())
                .build();
    }
}