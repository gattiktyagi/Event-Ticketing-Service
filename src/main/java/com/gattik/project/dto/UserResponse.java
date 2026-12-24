package com.gattik.project.dto;

import com.gattik.project.entity.Role;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String email,
        Role role
) {
}
