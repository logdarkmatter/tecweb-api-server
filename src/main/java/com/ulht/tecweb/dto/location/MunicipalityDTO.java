package com.ulht.tecweb.dto.location;

import com.ulht.tecweb.dto.BaseDTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class MunicipalityDTO extends BaseDTO {

    @NotBlank(message = "Municipality name is mandatory")
    @Size(max = 255, message = "Municipality name must be less than 255 characters")
    String name;

    @NotNull(message = "District id cannot be null")
    Long districtId;
}
