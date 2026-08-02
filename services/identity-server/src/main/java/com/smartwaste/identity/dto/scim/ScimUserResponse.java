package com.smartwaste.identity.dto.scim;

import lombok.Data;
import java.util.List;

@Data
public class ScimUserResponse {

    private String id;
    private String userName;
    private Name name;
    private List<Email> emails;

    @Data
    public static class Name {
        private String givenName;
        private String familyName;
    }

    @Data
    public static class Email {
        private String value;
    }
}