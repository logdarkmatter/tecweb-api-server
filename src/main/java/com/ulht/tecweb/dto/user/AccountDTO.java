package com.ulht.tecweb.dto.user;

import com.ulht.tecweb.dto.enums.LangKeyType;
import com.ulht.tecweb.dto.enums.PermissionType;
import com.ulht.tecweb.dto.enums.RoleType;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(callSuper = false)
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AccountDTO {

    @NotNull(message = "User Id cannot be null")
    Long userId;

    @Size(max = 255, message = "User name must be less than 255 characters")
    String userName;

    @NotNull(message = "Institution Id cannot be null")
    Long institutionId;

    @Size(max = 255, message = "Consent code must be less than 255 characters")
    String consentCode;

    @FutureOrPresent(message = "Consent code expiration date should be in the future or present")
    Instant consentCodeExpirationDate;

    @Size(max = 255, message = "First name must be less than 255 characters")
    String firstName;

    @Size(max = 255, message = "Last name must be less than 255 characters")
    String lastName;

    LangKeyType langKeyType;

    @NotNull(message = "Activated cannot be null")
    Boolean activated;

    Instant lastLogin;

    @NotEmpty(message = "User roles cannot be empty")
    List<RoleType> roles;

    List<PermissionType> permissions;

    public boolean isNew() {
        return userId == null;
    }
}
