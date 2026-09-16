package com.smartwaste.route.routepoint.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartwaste.route.routepoint.entity.RoutePoint;

public interface RoutePointRepository
        extends JpaRepository<RoutePoint, UUID> {

    List<RoutePoint> findByRouteIdOrderBySequenceAsc(UUID routeId);
}