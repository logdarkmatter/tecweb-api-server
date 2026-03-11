package com.ulht.tecweb.dto.enums;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Getter
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public enum RoleType {
    SYS_ADMIN("SYS_ADMIN", "SA"),
    USER("USER", "U");

    @NotBlank(message = "Role type is mandatory")
    @Size(max = 50, message = "Role type must be less than 50 characters")
    final String description;

    final String userPrefix;
}
