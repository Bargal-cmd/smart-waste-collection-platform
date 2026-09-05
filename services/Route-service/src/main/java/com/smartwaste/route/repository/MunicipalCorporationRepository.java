package com.smartwaste.route.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartwaste.route.entity.MunicipalCorporation;

public interface MunicipalCorporationRepository
        extends JpaRepository<MunicipalCorporation, UUID> {

    boolean existsByCorporationCode(String corporationCode);

    boolean existsByCorporationName(String corporationName);
}