package com.smartwaste.identity.audit.enums;
public enum AuditAction {

    // User
    CREATE_USER,
    UPDATE_USER,
    DELETE_USER,
    RESET_PASSWORD,
    GET_USER,
    GET_USERS,

    // Role
    CREATE_ROLE,
    GET_ROLE,
    GET_ROLES,
    ASSIGN_ROLE,
    REMOVE_ROLE,
    GET_USER_ROLES,

    // Group
    CREATE_GROUP,
    GET_GROUP,
    GET_GROUPS,
    DELETE_GROUP,
    ADD_MEMBER,
    REMOVE_MEMBER
}