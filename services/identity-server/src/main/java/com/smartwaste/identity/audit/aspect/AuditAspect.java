package com.smartwaste.identity.audit.aspect;

import lombok.RequiredArgsConstructor;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import com.smartwaste.identity.audit.annotation.Audit;
import com.smartwaste.identity.audit.enums.AuditStatus;
import com.smartwaste.identity.audit.service.AuditLogService;
import com.smartwaste.identity.audit.util.AuditContext;
import com.smartwaste.identity.audit.util.IpAddressResolver;

@Aspect
@Component
@RequiredArgsConstructor
public class AuditAspect {

    private final AuditLogService auditLogService;

    private final IpAddressResolver ipResolver;

    @AfterReturning("@annotation(audit)")
    public void auditSuccess(
            JoinPoint joinPoint,
            Audit audit) {

        auditLogService.log(

                AuditContext.getCurrentUsername(),

                audit.action(),

                audit.resource(),

                "-",

                AuditStatus.SUCCESS,

                ipResolver.getClientIp(),

                joinPoint.getSignature().getName() + " executed successfully."
        );
    }
}