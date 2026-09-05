package com.smartwaste.route.service;

import java.util.UUID;

import com.smartwaste.route.dto.request.CreateAreaRequest;
import com.smartwaste.route.dto.request.UpdateAreaRequest;
import com.smartwaste.route.dto.response.AreaResponse;
import com.smartwaste.route.dto.response.PageResponse;

public interface AreaService {

    AreaResponse createArea(CreateAreaRequest request);

    AreaResponse getAreaById(UUID id);

    PageResponse<AreaResponse> getAllAreas(int page, int size);

    PageResponse<AreaResponse> getAreasByCorporation(
            UUID corporationId,
            int page,
            int size);

    AreaResponse updateArea(
            UUID id,
            UpdateAreaRequest request);

    void deleteArea(UUID id);
}