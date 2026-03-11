package com.ulht.tecweb.dto.user;

import com.ulht.tecweb.dto.enums.GenderType;
import com.ulht.tecweb.dto.enums.LangKeyType;
import com.ulht.tecweb.dto.enums.PermissionType;
import com.ulht.tecweb.dto.enums.RoleType;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(callSuper = false)
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AdminUserDTO {

    Long id;

    @NotNull(message = "Institution Id cannot be null")
    Long institutionId;

    @Size(max = 255, message = "User name must be less than 255 characters")
    String userName;

    @Size(max = 255, message = "Password hash must be less than 255 characters")
    String password;

    @Size(max = 255, message = "Consent code must be less than 255 characters")
    String consentCode;

    @FutureOrPresent(message = "Consent code expiration date should be in the future or present")
    Instant consentCodeExpirationDate;

    @Size(max = 255, message = "First name must be less than 255 characters")
    String firstName;

    @Size(max = 255, message = "Last name must be less than 255 characters")
    String lastName;

    @Email(message = "Email should be valid")
    @Size(max = 255, message = "Email must be less than 255 characters")
    String email;

    @PastOrPresent(message = "Date of birth should be in the past or present")
    LocalDate dateOfBirth;

    GenderType genderType;

    LangKeyType langKeyType;

    @NotNull(message = "Activated cannot be null")
    Boolean activated;

    @NotEmpty(message = "User roles cannot be empty")
    List<RoleType> roles;

    List<PermissionType> permissions;


    public boolean isNew() {
        return id == null;
    }
}
