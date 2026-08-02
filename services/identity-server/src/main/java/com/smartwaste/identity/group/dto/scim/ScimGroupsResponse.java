package com.smartwaste.identity.group.dto.scim;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class ScimGroupsResponse {

    @JsonProperty("Resources")
    private List<Group> resources;

    @JsonProperty("totalResults")
    private int totalResults;

    @JsonProperty("startIndex")
    private int startIndex;

    @JsonProperty("itemsPerPage")
    private int itemsPerPage;

    @Data
    public static class Group {

        private String id;

        private String displayName;
    }
}