package com.smartwaste.identity.user.dto.scim;



import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScimResetPasswordRequest {

    private List<String> schemas;

    @JsonProperty("Operations")
    private List<Operation> operations;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Operation {

        private String op;

        private Value value;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Value {

        private String password;
    }
}