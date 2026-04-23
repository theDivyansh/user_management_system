package com.usermanagement.service;

import com.usermanagement.dto.AuthResponse;
import com.usermanagement.dto.LoginRequest;
import com.usermanagement.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}