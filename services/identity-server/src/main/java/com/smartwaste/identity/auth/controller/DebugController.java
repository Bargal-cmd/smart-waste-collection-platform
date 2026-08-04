package com.smartwaste.identity.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartwaste.identity.auth.service.TokenService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/debug")
@RequiredArgsConstructor
public class DebugController {

    private final TokenService tokenService;

    @GetMapping("/token")
    public String getToken() {
        return tokenService.getAccessToken();
    }
}