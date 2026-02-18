package com.azizbek.taskmanager.dto.user;

import lombok.Builder;
import lombok.Value;

import java.time.OffsetDateTime;
import java.util.UUID;

@Value
@Builder
public class UserResponse {
    UUID id;
    String fullName;
    String phone;
    OffsetDateTime createdAt;
}
