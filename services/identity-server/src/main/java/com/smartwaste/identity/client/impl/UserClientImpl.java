package com.smartwaste.identity.client.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import com.smartwaste.identity.auth.service.TokenService;
import com.smartwaste.identity.client.UserClient;
import com.smartwaste.identity.config.Wso2Properties;
import com.smartwaste.identity.exception.Wso2UnavailableException;
import com.smartwaste.identity.user.dto.request.ResetPasswordRequest;
import com.smartwaste.identity.user.dto.scim.ScimResetPasswordRequest;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
@RequiredArgsConstructor
public class UserClientImpl implements UserClient {
	
    private final RestClient restClient;
    private final Wso2Properties properties;
    private final TokenService tokenService;
    
    @Retry(name = "wso2", fallbackMethod = "resetPasswordFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "resetPasswordFallback")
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
    private RuntimeException handleFallback(Exception ex) {

        if (ex instanceof HttpClientErrorException clientException) {
            throw clientException;
        }

        return new Wso2UnavailableException(
                "WSO2 Identity Server is unavailable.",
                ex
        );
    }
    private void resetPasswordFallback(
            String id,
            ResetPasswordRequest request,
            Exception ex) {

        log.error(
                "Fallback: resetPassword(). UserId={}",
                id,
                ex);

        throw handleFallback(ex);
    }
}
