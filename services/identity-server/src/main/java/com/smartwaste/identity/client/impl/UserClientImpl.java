package com.smartwaste.identity.client.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.smartwaste.identity.auth.service.TokenService;
import com.smartwaste.identity.client.UserClient;
import com.smartwaste.identity.config.Wso2Properties;
import com.smartwaste.identity.user.dto.request.ResetPasswordRequest;
import com.smartwaste.identity.user.dto.scim.ScimResetPasswordRequest;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class UserClientImpl implements UserClient {
	
    private final RestClient restClient;
    private final Wso2Properties properties;
    private final TokenService tokenService;
	@Override
	public void resetPassword(String id,
	                          ResetPasswordRequest request) {

	    ScimResetPasswordRequest patchRequest =
	            new ScimResetPasswordRequest(

	                    List.of(
	                            "urn:ietf:params:scim:api:messages:2.0:PatchOp"
	                    ),

	                    List.of(

	                            new ScimResetPasswordRequest.Operation(

	                                    "replace",

	                                    new ScimResetPasswordRequest.Value(

	                                            request.getPassword()

	                                    )
	                            )
	                    )
	            );

	    restClient.patch()
	            .uri(properties.getScimBaseUrl() + "/Users/" + id)
	            .headers(headers -> headers.setBearerAuth(
	                    tokenService.getAccessToken()))
	            .body(patchRequest)
	            .retrieve()
	            .toBodilessEntity();
	}
}
