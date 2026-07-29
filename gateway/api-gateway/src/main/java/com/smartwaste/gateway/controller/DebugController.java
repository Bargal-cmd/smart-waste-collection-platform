package com.smartwaste.gateway.controller;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/debug")
public class DebugController {

	@GetMapping("/authorities")
	public Map<String, Object> authorities(
	        Authentication authentication,
	        @AuthenticationPrincipal Jwt jwt) {

	    return Map.of(
	            "claims", jwt.getClaims(),
	            "authorities", authentication.getAuthorities()
	    );
	}
}