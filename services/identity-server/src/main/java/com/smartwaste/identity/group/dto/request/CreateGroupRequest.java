package com.smartwaste.identity.group.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateGroupRequest {
	
	@NotBlank(message = "Display name is required")
	private String displayName;
	
}