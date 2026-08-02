package com.smartwaste.identity.dto.response;

import lombok.Data;

@Data
public class UserResponse {

    private String id;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
}