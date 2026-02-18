package com.azizbek.taskmanager.mapper;

import com.azizbek.taskmanager.domain.User;
import com.azizbek.taskmanager.dto.user.UserResponse;

/**
 * Manual mapping keeps things explicit (good for juniors).
 */
public final class UserMapper {
    private UserMapper() {}

    public static UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .phone(user.getPhone())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
