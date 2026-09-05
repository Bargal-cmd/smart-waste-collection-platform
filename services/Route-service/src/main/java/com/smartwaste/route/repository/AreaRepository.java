package com.smartwaste.route.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.smartwaste.route.entity.Area;

public interface AreaRepository extends JpaRepository<Area, UUID> {

    boolean existsByAreaCode(String areaCode);

    boolean existsByAreaCodeAndIdNot(String areaCode, UUID id);

    Page<Area> findByCorporationId(UUID corporationId, Pageable pageable);

    boolean existsByCorporationId(UUID corporationId);
}