package com.nexomega.dto;

import com.nexomega.user.Role;

import java.time.Instant;

public record PublicUserResponse(
        Long id,
        String username,
        Role role,
        Instant createdAt
) {
}