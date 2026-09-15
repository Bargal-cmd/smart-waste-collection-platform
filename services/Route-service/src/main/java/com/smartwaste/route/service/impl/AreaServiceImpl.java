package com.smartwaste.route.service.impl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartwaste.route.dto.request.CreateAreaRequest;
import com.smartwaste.route.dto.request.UpdateAreaRequest;
import com.smartwaste.route.dto.response.AreaResponse;
import com.smartwaste.route.dto.response.PageResponse;
import com.smartwaste.route.entity.Area;
import com.smartwaste.route.exception.ResourceNotFoundException;
import com.smartwaste.route.repository.AreaRepository;
import com.smartwaste.route.repository.MunicipalCorporationRepository;
import com.smartwaste.route.service.AreaService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AreaServiceImpl implements AreaService {

    private final AreaRepository areaRepository;
    private final MunicipalCorporationRepository corporationRepository;

    @Override
    public AreaResponse createArea(CreateAreaRequest request) {

        corporationRepository.findById(request.getCorporationId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Corporation not found: "
                                        + request.getCorporationId()));

        if (areaRepository.existsByAreaCode(request.getAreaCode())) {
            throw new IllegalArgumentException(
                    "Area code already exists: "
                            + request.getAreaCode());
        }

        LocalDateTime now = LocalDateTime.now();

        Area area = Area.builder()
                .areaCode(request.getAreaCode())
                .areaName(request.getAreaName())
                .corporationId(request.getCorporationId())
                .active(true)
                .createdAt(now)
                .updatedAt(now)
                .build();

        return toResponse(areaRepository.save(area));
    }

    @Override
    @Transactional(readOnly = true)
    public AreaResponse getAreaById(UUID id) {

        Area area = areaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Area not found: " + id));

        return toResponse(area);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<AreaResponse> getAllAreas(
            int page,
            int size) {

        Page<Area> areaPage =
                areaRepository.findAll(
                        PageRequest.of(page, size));

        return toPageResponse(areaPage);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<AreaResponse> getAreasByCorporation(
            UUID corporationId,
            int page,
            int size) {

        corporationRepository.findById(corporationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Corporation not found: "
                                        + corporationId));

        Page<Area> areaPage =
                areaRepository.findByCorporationId(
                        corporationId,
                        PageRequest.of(page, size));

        return toPageResponse(areaPage);
    }

    @Override
    public AreaResponse updateArea(
            UUID id,
            UpdateAreaRequest request) {

        Area area = areaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Area not found: " + id));

        if (areaRepository.existsByAreaCodeAndIdNot(
                request.getAreaCode(),
                id)) {

            throw new IllegalArgumentException(
                    "Area code already exists: "
                            + request.getAreaCode());
        }

        area.setAreaCode(request.getAreaCode());
        area.setAreaName(request.getAreaName());
        area.setActive(request.getActive());
        area.setUpdatedAt(LocalDateTime.now());

        return toResponse(areaRepository.save(area));
    }

    @Override
    public void deleteArea(UUID id) {

        Area area = areaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Area not found: " + id));

        areaRepository.delete(area);
    }

    private AreaResponse toResponse(Area area) {

        return AreaResponse.builder()
                .id(area.getId())
                .areaCode(area.getAreaCode())
                .areaName(area.getAreaName())
                .corporationId(area.getCorporationId())
                .active(area.getActive())
                .createdAt(area.getCreatedAt())
                .updatedAt(area.getUpdatedAt())
                .build();
    }

    private PageResponse<AreaResponse> toPageResponse(
            Page<Area> areaPage) {

        return PageResponse.<AreaResponse>builder()
                .content(
                        areaPage.getContent()
                                .stream()
                                .map(this::toResponse)
                                .toList()
                )
                .page(areaPage.getNumber())
                .size(areaPage.getSize())
                .totalElements(areaPage.getTotalElements())
                .totalPages(areaPage.getTotalPages())
                .first(areaPage.isFirst())
                .last(areaPage.isLast())
                .build();
    }
}