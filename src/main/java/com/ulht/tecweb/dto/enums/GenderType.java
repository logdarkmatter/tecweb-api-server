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
public enum GenderType {
    MALE("MALE"),
    FEMALE("FEMALE"),
    OTHER("OTHER"),
    DONT_WANT_TO_SAY("DONT_WANT_TO_SAY");

    @NotBlank(message = "Gender type is mandatory")
    @Size(max = 10, message = "Gender type must be less than 10 characters")
    final String description;
}
