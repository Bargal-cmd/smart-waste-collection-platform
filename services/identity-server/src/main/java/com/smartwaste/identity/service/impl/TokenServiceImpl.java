package com.smartwaste.identity.service.impl;

import com.smartwaste.identity.config.Wso2Properties;
import com.smartwaste.identity.dto.response.TokenResponse;
import com.smartwaste.identity.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class TokenServiceImpl implements TokenService {

    private final RestClient restClient;
    private final Wso2Properties properties;

    @Override
    public String getAccessToken() {
    	System.out.println("Client ID: " + properties.getClientId());
    	System.out.println("Client Secret: " + properties.getClientSecret());

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type", "client_credentials");

        TokenResponse response = restClient.post()
                .uri(properties.getBaseUrl() + "/oauth2/token")
                .headers(headers -> headers.setBasicAuth(
                        properties.getClientId(),
                        properties.getClientSecret()))
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(form)
                .retrieve()
                .body(TokenResponse.class);

        if (response == null || response.getAccessToken() == null) {
            throw new RuntimeException("Unable to obtain access token from WSO2");
        }

        return response.getAccessToken();
    }
}