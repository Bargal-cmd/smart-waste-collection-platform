package com.smartwaste.identity.audit.annotation;

import com.smartwaste.identity.audit.enums.AuditAction;
import com.smartwaste.identity.audit.enums.AuditResource;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Audit {

    AuditAction action();

    AuditResource resource();
}