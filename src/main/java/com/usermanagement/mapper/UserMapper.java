package com.usermanagement.mapper;

import com.usermanagement.dto.AuthResponse;
import com.usermanagement.dto.UserResponse;
import com.usermanagement.entity.User;

public final class UserMapper {

    private UserMapper() {
    }

    public static UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

    public static AuthResponse toAuthResponse(User user, String token) {
        return new AuthResponse(token, "Bearer", toResponse(user));
    }
}