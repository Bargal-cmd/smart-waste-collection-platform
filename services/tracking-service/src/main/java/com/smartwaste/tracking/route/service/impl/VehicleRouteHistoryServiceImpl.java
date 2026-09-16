package com.smartwaste.tracking.route.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartwaste.tracking.dto.response.PageResponse;
import com.smartwaste.tracking.route.dto.RouteHistoryPointResponse;
import com.smartwaste.tracking.route.dto.VehicleRouteHistoryResponse;
import com.smartwaste.tracking.route.entity.VehicleRouteHistory;
import com.smartwaste.tracking.route.repository.VehicleRouteHistoryRepository;
import com.smartwaste.tracking.route.service.VehicleRouteHistoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class VehicleRouteHistoryServiceImpl
        implements VehicleRouteHistoryService {

    private final VehicleRouteHistoryRepository repository;

    @Override
    public PageResponse<VehicleRouteHistoryResponse> getByVehicleId(
            UUID vehicleId,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<VehicleRouteHistory> historyPage =
                repository.findByVehicleIdOrderByRecordedAtAsc(vehicleId, pageable);

        return toPageResponse(historyPage);
    }

    @Override
    public PageResponse<VehicleRouteHistoryResponse> getByRouteId(
            UUID routeId,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<VehicleRouteHistory> historyPage =
                repository.findByRouteIdOrderByRecordedAtAsc(routeId, pageable);

        return toPageResponse(historyPage);
    }

    @Override
    public PageResponse<VehicleRouteHistoryResponse>
            getByVehicleAndTimeRange(
                    UUID vehicleId,
                    LocalDateTime start,
                    LocalDateTime end,
                    int page,
                    int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<VehicleRouteHistory> historyPage =
                repository.findByVehicleIdAndRecordedAtBetweenOrderByRecordedAtAsc(
                        vehicleId,
                        start,
                        end,
                        pageable
                );

        return toPageResponse(historyPage);
    }

    private PageResponse<VehicleRouteHistoryResponse> toPageResponse(
            Page<VehicleRouteHistory> page) {

        return PageResponse.<VehicleRouteHistoryResponse>builder()
                .content(
                        page.getContent()
                                .stream()
                                .map(this::toResponse)
                                .toList()
                )
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .build();
    }

    private VehicleRouteHistoryResponse toResponse(
            VehicleRouteHistory history) {

        return VehicleRouteHistoryResponse.builder()
                .id(history.getId())
                .vehicleId(history.getVehicleId())
                .routeId(history.getRouteId())
                .latitude(history.getLatitude())
                .longitude(history.getLongitude())
                .speed(history.getSpeed())
                .heading(history.getHeading())
                .recordedAt(history.getRecordedAt())
                .build();
    }
    
    @Override
    public PageResponse<RouteHistoryPointResponse> getPlayback(
            UUID vehicleId,
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(page, size);

        Page<VehicleRouteHistory> historyPage =
                repository.findByVehicleIdOrderByRecordedAtAsc(
                        vehicleId,
                        pageable
                );

        List<RouteHistoryPointResponse> content =
                historyPage.getContent()
                        .stream()
                        .map(historyPoint ->
                                RouteHistoryPointResponse.builder()
                                        .vehicleId(historyPoint.getVehicleId())
                                        .routeId(historyPoint.getRouteId())
                                        .latitude(historyPoint.getLatitude())
                                        .longitude(historyPoint.getLongitude())
                                        .speed(historyPoint.getSpeed())
                                        .heading(historyPoint.getHeading())
                                        .recordedAt(historyPoint.getRecordedAt())
                                        .build()
                        )
                        .toList();

        return PageResponse.<RouteHistoryPointResponse>builder()
                .content(content)
                .page(historyPage.getNumber())
                .size(historyPage.getSize())
                .totalElements(historyPage.getTotalElements())
                .totalPages(historyPage.getTotalPages())
                .first(historyPage.isFirst())
                .last(historyPage.isLast())
                .build();
    }
}