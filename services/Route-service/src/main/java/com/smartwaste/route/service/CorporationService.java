package com.smartwaste.route.service;

import java.util.UUID;

import com.smartwaste.route.dto.request.CreateCorporationRequest;
import com.smartwaste.route.dto.request.UpdateCorporationRequest;
import com.smartwaste.route.dto.response.CorporationResponse;
import com.smartwaste.route.dto.response.PageResponse;


public interface CorporationService {

    CorporationResponse createCorporation(CreateCorporationRequest request);

    CorporationResponse getCorporationById(UUID id);

    PageResponse<CorporationResponse> getAllCorporations(int page, int size);

    CorporationResponse updateCorporation(
            UUID id,
            UpdateCorporationRequest request);

    void deleteCorporation(UUID id);
}