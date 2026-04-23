package com.usermanagement.dto;

public record AuthResponse(String token, String tokenType, UserResponse user) {
}