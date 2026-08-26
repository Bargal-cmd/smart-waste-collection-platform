package com.smartwaste.assignment.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartwaste.assignment.dto.request.CreateAssignmentRequest;
import com.smartwaste.assignment.dto.request.UpdateAssignmentRequest;
import com.smartwaste.assignment.dto.response.AssignmentResponse;
import com.smartwaste.assignment.dto.response.PageResponse;
import com.smartwaste.assignment.entity.DriverAssignment;
import com.smartwaste.assignment.enums.AssignmentStatus;
import com.smartwaste.assignment.exception.DuplicateResourceException;
import com.smartwaste.assignment.exception.ResourceNotFoundException;
import com.smartwaste.assignment.kafka.mapper.AssignmentEventMapper;
import com.smartwaste.assignment.kafka.producer.AssignmentEventProducer;
import com.smartwaste.assignment.mapper.AssignmentMapper;
import com.smartwaste.assignment.repository.DriverAssignmentRepository;
import com.smartwaste.assignment.service.AssignmentService;
import com.smartwaste.common.kafka.enums.EventType;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class AssignmentServiceImpl implements AssignmentService {

    private final DriverAssignmentRepository repository;
    private final AssignmentMapper mapper;
    private final AssignmentEventProducer assignmentEventProducer;
    private final AssignmentEventMapper assignmentEventMapper;

    @Override
    public AssignmentResponse createAssignment(CreateAssignmentRequest request) {

        log.info("Assigning Driver {} to Vehicle {}",
                request.getDriverId(),
                request.getVehicleId());

        if (repository.existsByDriverId(request.getDriverId())) {
            throw new DuplicateResourceException("Driver is already assigned.");
        }

        if (repository.existsByVehicleId(request.getVehicleId())) {
            throw new DuplicateResourceException(
                    "Vehicle is already assigned.");
        }

        DriverAssignment assignment = mapper.toEntity(request);

        DriverAssignment saved = repository.save(assignment);

        assignmentEventProducer.publishAssignmentEvent(
                assignmentEventMapper.toAssignmentEvent(
                        saved,
                        EventType.ASSIGNED));

        log.info("Assignment created successfully : {}", saved.getId());

        return mapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public AssignmentResponse getAssignmentById(UUID id) {

        DriverAssignment assignment = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Assignment not found : " + id));

        return mapper.toResponse(assignment);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<AssignmentResponse> getAllAssignments(
            int page,
            int size,
            String sort) {

        Pageable pageable = createPageable(page, size, sort);

        Page<DriverAssignment> assignmentPage =
                repository.findAll(pageable);

        List<AssignmentResponse> content =
                assignmentPage.getContent()
                        .stream()
                        .map(mapper::toResponse)
                        .toList();

        return PageResponse.<AssignmentResponse>builder()
                .content(content)
                .page(assignmentPage.getNumber())
                .size(assignmentPage.getSize())
                .totalElements(assignmentPage.getTotalElements())
                .totalPages(assignmentPage.getTotalPages())
                .first(assignmentPage.isFirst())
                .last(assignmentPage.isLast())
                .build();
    }
    @Override
    public AssignmentResponse updateAssignment(
            UUID id,
            UpdateAssignmentRequest request) {

        DriverAssignment assignment = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Assignment not found : " + id));

        assignment.setDriverId(request.getDriverId());
        assignment.setVehicleId(request.getVehicleId());
        assignment.setUpdatedAt(LocalDateTime.now());

        DriverAssignment updated = repository.save(assignment);

        assignmentEventProducer.publishAssignmentEvent(
                assignmentEventMapper.toAssignmentEvent(
                        updated,
                        EventType.ASSIGNED));

        log.info("Assignment updated successfully : {}", updated.getId());

        return mapper.toResponse(updated);
    }

    @Override
    public void deleteAssignment(UUID id) {

        DriverAssignment assignment = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Assignment not found : " + id));

        assignment.setStatus(AssignmentStatus.UNASSIGNED);
        assignment.setUnassignedAt(LocalDateTime.now());
        assignment.setUpdatedAt(LocalDateTime.now());

        repository.save(assignment);

        assignmentEventProducer.publishAssignmentEvent(
                assignmentEventMapper.toAssignmentEvent(
                        assignment,
                        EventType.UNASSIGNED));

        log.info("Assignment removed successfully : {}", id);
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
                Sort.by(direction, property)
        );
    }

}