package com.smartwaste.assignment.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartwaste.assignment.dto.request.CreateAssignmentRequest;
import com.smartwaste.assignment.dto.request.UpdateAssignmentRequest;
import com.smartwaste.assignment.dto.response.AssignmentResponse;
import com.smartwaste.assignment.entity.DriverAssignment;
import com.smartwaste.assignment.enums.AssignmentStatus;
import com.smartwaste.assignment.exception.AssignmentNotFoundException;
import com.smartwaste.assignment.exception.DuplicateAssignmentException;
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
            throw new DuplicateAssignmentException(
                    "Driver is already assigned.");
        }

        if (repository.existsByVehicleId(request.getVehicleId())) {
            throw new DuplicateAssignmentException(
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
                        new AssignmentNotFoundException(
                                "Assignment not found : " + id));

        return mapper.toResponse(assignment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssignmentResponse> getAllAssignments() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public AssignmentResponse updateAssignment(
            UUID id,
            UpdateAssignmentRequest request) {

        DriverAssignment assignment = repository.findById(id)
                .orElseThrow(() ->
                        new AssignmentNotFoundException(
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
                        new AssignmentNotFoundException(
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

}