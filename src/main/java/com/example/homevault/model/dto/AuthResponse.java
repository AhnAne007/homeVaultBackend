package com.example.homevault.model.dto;

public record AuthResponse(String accessToken, String tokenType, Long expiresInSeconds) {}