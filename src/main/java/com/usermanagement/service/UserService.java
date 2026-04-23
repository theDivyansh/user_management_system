package com.usermanagement.service;

import com.usermanagement.dto.UpdateProfileRequest;
import com.usermanagement.dto.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    UserResponse getCurrentUser(String email);

    UserResponse updateCurrentUser(String email, UpdateProfileRequest request);

    Page<UserResponse> getUsers(Pageable pageable);

    void deleteUser(Long id);
}