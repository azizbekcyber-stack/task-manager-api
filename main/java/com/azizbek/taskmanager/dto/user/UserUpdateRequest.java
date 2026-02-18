package com.azizbek.taskmanager.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateRequest {
    @NotBlank
    @Size(min = 3, max = 120)
    private String fullName;

    @NotBlank
    @Pattern(regexp = "^(\\+?998)?\\d{9}$", message = "Phone must be like +998901234567 or 998901234567 or 901234567")
    private String phone;
}
