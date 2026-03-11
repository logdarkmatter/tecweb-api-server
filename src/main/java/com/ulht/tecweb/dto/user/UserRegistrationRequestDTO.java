package com.ulht.tecweb.dto.user;

import com.ulht.tecweb.dto.enums.GenderType;
import com.ulht.tecweb.dto.enums.LangKeyType;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(callSuper = false)
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRegistrationRequestDTO {

    @NotNull(message = "Institution ID is mandatory")
    Long institutionId;

    @NotBlank(message = "Password is mandatory")
    @Size(max = 255, message = "Password must be less than 255 characters")
    String password;

    @Size(max = 255, message = "First name must be less than 255 characters")
    String firstName;

    @Size(max = 255, message = "Last name must be less than 255 characters")
    String lastName;

    @PastOrPresent(message = "Date of birth should be in the past or present")
    LocalDate dateOfBirth;

    @Email(message = "Email should be valid")
    @Size(max = 255, message = "Email must be less than 255 characters")
    String email;

    GenderType genderType;

    LangKeyType langKeyType;

}
