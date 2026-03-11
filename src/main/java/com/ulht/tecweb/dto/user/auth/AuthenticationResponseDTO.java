package com.ulht.tecweb.dto.user.auth;

import jakarta.validation.constraints.NotBlank;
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
public class AuthenticationResponseDTO {

    @NotBlank(message = "Access token cannot be null")
    private String accessToken;

    @NotBlank(message = "Refresh token cannot be null")
    private String refreshToken;
}
