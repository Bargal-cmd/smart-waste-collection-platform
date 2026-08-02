package com.smartwaste.identity.group.dto.scim;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScimRemoveGroupMemberRequest {

    private List<String> schemas;

    @JsonProperty("Operations")
    private List<Operation> operations;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Operation {

        private String op;

        private String path;
    }
}