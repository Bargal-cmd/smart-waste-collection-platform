package com.smartwaste.route.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.route.dto.request.CreateRouteRequest;
import com.smartwaste.route.dto.request.UpdateRouteRequest;
import com.smartwaste.route.dto.response.PageResponse;
import com.smartwaste.route.dto.response.RouteResponse;
import com.smartwaste.route.entity.Route;
import com.smartwaste.route.exception.DuplicateResourceException;
import com.smartwaste.route.exception.ResourceNotFoundException;
import com.smartwaste.route.kafka.mapper.RouteEventMapper;
import com.smartwaste.route.kafka.producer.RouteEventProducer;
import com.smartwaste.route.mapper.RouteMapper;
import com.smartwaste.route.repository.AreaRepository;
import com.smartwaste.route.repository.RouteRepository;
import com.smartwaste.route.service.RouteService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class RouteServiceImpl implements RouteService {

    private final RouteRepository repository;
    private final AreaRepository areaRepository;
    private final RouteMapper mapper;
    private final RouteEventProducer routeEventProducer;
    private final RouteEventMapper routeEventMapper;

    @Override
    public RouteResponse createRoute(CreateRouteRequest request) {

        log.info("Creating route : {}", request.getRouteCode());

        if (repository.existsByRouteCode(request.getRouteCode())) {
            throw new DuplicateResourceException(
                    "Route already exists with code : "
                            + request.getRouteCode());
        }

        // Validate Area
        areaRepository.findById(request.getAreaId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Area not found : "
                                        + request.getAreaId()));

        Route route = mapper.toEntity(request);

        route.setCreatedAt(LocalDateTime.now());
        route.setUpdatedAt(LocalDateTime.now());

        Route savedRoute = repository.save(route);

        routeEventProducer.publishRouteEvent(
                routeEventMapper.toRouteEvent(
                        savedRoute,
                        EventType.ROUTE_CREATED));

        log.info(
                "Route created successfully : {}, areaId : {}",
                savedRoute.getId(),
                savedRoute.getAreaId());

        return mapper.toResponse(savedRoute);
    }

    @Override
    @Transactional(readOnly = true)
    public RouteResponse getRouteById(UUID id) {

        Route route = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Route not found : " + id));

        return mapper.toResponse(route);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<RouteResponse> getAllRoutes(
            int page,
            int size,
            String sort) {

        Pageable pageable = createPageable(page, size, sort);

        Page<Route> routePage =
                repository.findAll(pageable);

        List<RouteResponse> content =
                routePage.getContent()
                        .stream()
                        .map(mapper::toResponse)
                        .toList();

        return PageResponse.<RouteResponse>builder()
                .content(content)
                .page(routePage.getNumber())
                .size(routePage.getSize())
                .totalElements(routePage.getTotalElements())
                .totalPages(routePage.getTotalPages())
                .first(routePage.isFirst())
                .last(routePage.isLast())
                .build();
    }

    @Override
    public RouteResponse updateRoute(
            UUID id,
            UpdateRouteRequest request) {

        Route route = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Route not found : " + id));

        route.setRouteName(request.getRouteName());
        route.setStartLocation(request.getStartLocation());
        route.setEndLocation(request.getEndLocation());
        route.setTotalDistance(request.getTotalDistance());
        route.setEstimatedDuration(request.getEstimatedDuration());
        route.setAssignedVehicleId(request.getAssignedVehicleId());
        route.setStatus(request.getStatus());
        route.setUpdatedAt(LocalDateTime.now());

        Route updatedRoute = repository.save(route);

        routeEventProducer.publishRouteEvent(
                routeEventMapper.toRouteEvent(
                        updatedRoute,
                        EventType.ROUTE_UPDATED));

        log.info(
                "Route updated successfully : {}",
                updatedRoute.getId());

        return mapper.toResponse(updatedRoute);
    }

    @Override
    public void deleteRoute(UUID id) {

        Route route = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Route not found : " + id));

        // Publish event before deleting entity
        routeEventProducer.publishRouteEvent(
                routeEventMapper.toRouteEvent(
                        route,
                        EventType.ROUTE_DELETED));

        repository.delete(route);

        log.info(
                "Route deleted successfully : {}",
                id);
    }

    private Pageable createPageable(
            int page,
            int size,
            String sort) {

        String[] sortParts = sort.split(",");

        String property = sortParts[0];

        Sort.Direction direction =
                sortParts.length > 1
                        ? Sort.Direction.fromString(sortParts[1])
                        : Sort.Direction.ASC;

        return PageRequest.of(
                page,
                size,
                Sort.by(direction, property));
    }
}