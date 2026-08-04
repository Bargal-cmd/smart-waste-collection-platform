package com.smartwaste.identity.audit.service.impl;

import org.springframework.stereotype.Service;

import com.smartwaste.identity.audit.entity.AuditLog;
import com.smartwaste.identity.audit.enums.AuditAction;
import com.smartwaste.identity.audit.enums.AuditResource;
import com.smartwaste.identity.audit.enums.AuditStatus;
import com.smartwaste.identity.audit.repository.AuditLogRepository;
import com.smartwaste.identity.audit.service.AuditLogService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository repository;

    @Override
   public  void log(
            String username,
            AuditAction action,
            AuditResource resource,
            String resourceId,
            AuditStatus status,
            String ipAddress,
            String details
    ) {
        AuditLog auditLog = new AuditLog();

        auditLog.setUsername(username);
        auditLog.setAction(action.name());

        auditLog.setResource(resource.name());

        auditLog.setStatus(status.name());

        auditLog.setResourceId(resourceId);
        auditLog.setIpAddress(ipAddress);
        auditLog.setDetails(details);

        repository.save(auditLog);
    }
}