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
public enum PermissionType {
    READ("READ"),
    CREATE("CREATE"),
    UPDATE("UPDATE"),
    DELETE("DELETE"),
    EXECUTE("EXECUTE"),
    ARCHIVE("ARCHIVE"),
    SHARE("SHARE");

    @NotBlank(message = "Permission type description is mandatory")
    @Size(max = 10, message = "Permission type description must be less than 10 characters")
    final String description;
}
