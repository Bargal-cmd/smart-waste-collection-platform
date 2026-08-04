package com.smartwaste.identity.audit.service;

import com.smartwaste.identity.audit.enums.AuditAction;
import com.smartwaste.identity.audit.enums.AuditResource;
import com.smartwaste.identity.audit.enums.AuditStatus;

public interface AuditLogService {

    void log(
            String username,
            AuditAction action,
            AuditResource resource,
            String resourceId,
            AuditStatus status,
            String ipAddress,
            String details
    );
}