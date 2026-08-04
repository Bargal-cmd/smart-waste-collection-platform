package com.smartwaste.identity.auth.service.impl;

import java.time.Instant;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import com.smartwaste.identity.auth.service.TokenService;
import com.smartwaste.identity.config.Wso2Properties;
import com.smartwaste.identity.dto.response.TokenResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class TokenServiceImpl implements TokenService {

    private final RestClient restClient;
    private final Wso2Properties properties;

    private String cachedToken;

    private Instant expiryTime;

    @Override
    public synchronized String getAccessToken() {
//
//        if (cachedToken != null
//                && expiryTime != null
//                && Instant.now().isBefore(expiryTime.minusSeconds(60))) {
//        	log.info("Using cached OAuth token");
//
//            return cachedToken;
//        }

    	MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
    	form.add("grant_type", "client_credentials");

    	form.add(
    	    "scope",
    	    "internal_user_mgt_list " +
    	    "internal_user_mgt_view " +
    	    "internal_user_mgt_create " +
    	    "internal_user_mgt_update " +
    	    "internal_user_mgt_delete"
    	);
        TokenResponse response = restClient.post()
                .uri(properties.getBaseUrl() + "/oauth2/token")
                .headers(headers -> headers.setBasicAuth(
                        properties.getClientId(),
                        properties.getClientSecret()))
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(form)
                .retrieve()
                .body(TokenResponse.class);
        System.out.println("==================================================");
        System.out.println(response.getAccessToken());
        System.out.println("==================================================");
        log.info("Token Type : {}", response.getTokenType());
        log.info("Scope      : {}", response.getScope());
        log.info("Token      : {}", response.getAccessToken().substring(0, 50) + "...");
        log.info("Requesting new OAuth token from WSO2");
        cachedToken = response.getAccessToken();

        expiryTime = Instant.now()
                .plusSeconds(response.getExpiresIn());

        return cachedToken;
    }
}