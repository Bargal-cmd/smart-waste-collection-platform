package com.smartwaste.identity.dto.scim;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ScimAssignRoleRequest {

    private List<String> schemas;

    @JsonProperty("Operations")
    private List<Operation> operations;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Operation {

        private String op;

        private String path;

        private List<User> value;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class User {

        private String value;
    }
}