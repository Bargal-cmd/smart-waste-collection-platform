package com.smartwaste.identity.group.dto.scim;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScimCreateGroupRequest {

    private List<String> schemas;

    private String displayName;
}