package com.ulht.tecweb.dto.user;

import com.ulht.tecweb.dto.BaseDTO;
import com.ulht.tecweb.dto.enums.PermissionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(callSuper = false)
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PermissionDTO extends BaseDTO {

    @NotBlank(message = "Permission is mandatory")
    @Size(max = 255, message = "Permission must be less than 255 characters")
    PermissionType permission;

    @Size(max = 255, message = "Description must be less than 255 characters")
    String description;
}
