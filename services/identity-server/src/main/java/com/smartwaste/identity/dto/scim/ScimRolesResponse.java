package com.smartwaste.identity.dto.scim;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class ScimRolesResponse {

    @JsonProperty("Resources")
    private List<Role> resources;

    @Data
    public static class Role {

        private String id;

        private String displayName;

        private List<User> users;
    }

    @Data
    public static class User {

        private String value;

        private String display;

        @JsonProperty("$ref")
        private String ref;
    }
}