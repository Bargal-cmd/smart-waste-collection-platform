package com.smartwaste.identity.group.dto.scim;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScimGroupMemberPatchRequest {

    private List<String> schemas;

    @JsonProperty("Operations")
    private List<Operation> operations;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Operation {

        private String op;

        private String path;

        private List<Member> value;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Member {

        private String value;
    }
}