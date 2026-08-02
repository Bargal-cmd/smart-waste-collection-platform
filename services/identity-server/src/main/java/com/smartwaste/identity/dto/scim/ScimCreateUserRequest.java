package com.smartwaste.identity.dto.scim;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ScimCreateUserRequest {

    private List<String> schemas;
    private String userName;
    private String password;
    private Name name;
    private List<Email> emails;

    @Data
    @AllArgsConstructor
    public static class Name {
        private String givenName;
        private String familyName;
    }

    @Data
    @AllArgsConstructor
    public static class Email {
        private String value;
        private boolean primary;
    }
}