package com.smartwaste.identity.dto.scim;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class ScimUsersResponse {

    @JsonProperty("Resources")
    private List<Resource> resources;

    @Data
    public static class Resource {

        private String id;
        private String userName;
        private Name name;
        private List<Email> emails;
    }

    @Data
    public static class Name {

        private String givenName;
        private String familyName;
    }

    @Data
    public static class Email {

        private String value;
    }
    @JsonProperty("totalResults")
    private int totalResults;

    @JsonProperty("startIndex")
    private int startIndex;

    @JsonProperty("itemsPerPage")
    private int itemsPerPage;
}