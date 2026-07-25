package com.smartwaste.route.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartwaste.route.entity.Route;

public interface RouteRepository extends JpaRepository<Route, UUID> {

    Optional<Route> findByRouteCode(String routeCode);

    boolean existsByRouteCode(String routeCode);

}