package com.nexomega.dto;

import com.nexomega.user.Role;
import com.nexomega.user.UserStatus;

import java.time.Instant;

public record UserResponse(
        Long id,
        String username,
        String email,
        Role role,
        UserStatus status,
        Instant createdAt
) {
}