package com.smartwaste.route.service.impl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartwaste.route.dto.request.CreateCorporationRequest;
import com.smartwaste.route.dto.request.UpdateCorporationRequest;
import com.smartwaste.route.dto.response.CorporationResponse;
import com.smartwaste.route.dto.response.PageResponse;
import com.smartwaste.route.entity.MunicipalCorporation;
import com.smartwaste.route.exception.ResourceNotFoundException;
import com.smartwaste.route.repository.AreaRepository;
import com.smartwaste.route.repository.MunicipalCorporationRepository;
import com.smartwaste.route.service.CorporationService;
// PageResponse ka existing import use karo

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CorporationServiceImpl implements CorporationService {

    private final MunicipalCorporationRepository corporationRepository;
    private final AreaRepository areaRepository;

    @Override
    public CorporationResponse createCorporation(
            CreateCorporationRequest request) {

        if (corporationRepository
                .existsByCorporationCode(request.getCorporationCode())) {

            throw new IllegalArgumentException(
                    "Corporation code already exists: "
                            + request.getCorporationCode());
        }

        if (corporationRepository
                .existsByCorporationName(request.getCorporationName())) {

            throw new IllegalArgumentException(
                    "Corporation name already exists: "
                            + request.getCorporationName());
        }

        LocalDateTime now = LocalDateTime.now();

        MunicipalCorporation corporation =
                MunicipalCorporation.builder()
                        .corporationCode(request.getCorporationCode())
                        .corporationName(request.getCorporationName())
                        .active(true)
                        .createdAt(now)
                        .updatedAt(now)
                        .build();

        return toResponse(corporationRepository.save(corporation));
    }

    @Override
    @Transactional(readOnly = true)
    public CorporationResponse getCorporationById(UUID id) {

        MunicipalCorporation corporation =
                corporationRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Corporation not found: " + id));

        return toResponse(corporation);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<CorporationResponse> getAllCorporations(
            int page,
            int size) {

        Page<MunicipalCorporation> corporationPage =
                corporationRepository.findAll(
                        PageRequest.of(page, size));

        return PageResponse.<CorporationResponse>builder()
                .content(
                        corporationPage.getContent()
                                .stream()
                                .map(this::toResponse)
                                .toList()
                )
                .page(corporationPage.getNumber())
                .size(corporationPage.getSize())
                .totalElements(corporationPage.getTotalElements())
                .totalPages(corporationPage.getTotalPages())
                .first(corporationPage.isFirst())
                .last(corporationPage.isLast())
                .build();
    }

    @Override
    public CorporationResponse updateCorporation(
            UUID id,
            UpdateCorporationRequest request) {

        MunicipalCorporation corporation =
                corporationRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Corporation not found: " + id));

        if (corporationRepository
                .existsByCorporationCode(request.getCorporationCode())
                && !corporation.getCorporationCode()
                        .equals(request.getCorporationCode())) {

            throw new IllegalArgumentException(
                    "Corporation code already exists: "
                            + request.getCorporationCode());
        }

        if (corporationRepository
                .existsByCorporationName(request.getCorporationName())
                && !corporation.getCorporationName()
                        .equals(request.getCorporationName())) {

            throw new IllegalArgumentException(
                    "Corporation name already exists: "
                            + request.getCorporationName());
        }

        corporation.setCorporationCode(request.getCorporationCode());
        corporation.setCorporationName(request.getCorporationName());
        corporation.setActive(request.getActive());
        corporation.setUpdatedAt(LocalDateTime.now());

        return toResponse(corporationRepository.save(corporation));
    }

    @Override
    public void deleteCorporation(UUID id) {

        MunicipalCorporation corporation =
                corporationRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Corporation not found: " + id));

        if (areaRepository.existsByCorporationId(id)) {
            throw new IllegalStateException(
                    "Corporation cannot be deleted because areas are assigned to it");
        }

        corporationRepository.delete(corporation);
    }

    private CorporationResponse toResponse(
            MunicipalCorporation corporation) {

        return CorporationResponse.builder()
                .id(corporation.getId())
                .corporationCode(corporation.getCorporationCode())
                .corporationName(corporation.getCorporationName())
                .active(corporation.getActive())
                .createdAt(corporation.getCreatedAt())
                .updatedAt(corporation.getUpdatedAt())
                .build();
    }
}