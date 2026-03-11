package com.ulht.tecweb.dto.institution;

import com.ulht.tecweb.dto.BaseDTO;
import jakarta.validation.constraints.*;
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
public class InstitutionDTO extends BaseDTO {

    @NotNull(message = "District id cannot be null")
    Long districtId;

    @NotNull(message = "District id cannot be null")
    Long municipalityId;

    @NotBlank(message = "Name is mandatory")
    @Size(max = 255, message = "Name must be less than 255 characters")
    String name;

    @NotBlank(message = "Street is mandatory")
    @Size(max = 510, message = "Street must be less than 510 characters")
    String street;

    @NotBlank(message = "Postal code is mandatory")
    @Pattern(regexp = "^\\d{4}-\\d{3}$", message = "Invalid postal code")
    @Size(max = 10, message = "Postal code must be less than 255 characters")
    String postalCode;

    @NotBlank(message = "City is mandatory")
    @Size(max = 255, message = "City must be less than 255 characters")
    String city;

    @Size(max = 255, message = "Contract person name must be less than 255 characters")
    String contactPersonName;

    @Email
    @Size(max = 255, message = "Contract person email must be less than 255 characters")
    String contactPersonEmail;

    @Pattern(regexp = "^(9[1236]\\d{7}|2\\d{8})$", message = "Invalid phone number")
    @Size(max = 20, message = "Contract person phone must be less than 255 characters")
    String contractPersonPhone;
}
