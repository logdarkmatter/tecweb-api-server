package com.ulht.tecweb.dto.user.auth;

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
public class PasswordChangeDTO {

    @NotBlank(message = "Current password cannot be blank")
    @Size(max = 255, message = "Current password must be less than 255 characters")
    String currentPassword;

    @NotBlank(message = "New password cannot be blank")
    @Size(max = 255, message = "New password must be less than 255 characters")
    String newPassword;
}
