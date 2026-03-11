package com.ulht.tecweb.dto.user;

import com.ulht.tecweb.dto.BaseDTO;
import com.ulht.tecweb.dto.enums.RoleType;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(callSuper = false)
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleDTO extends BaseDTO {

    RoleType role;

    @Size(max = 255, message = "Description must be less than 255 characters")
    String description;

    List<PermissionDTO> permissions;
}
