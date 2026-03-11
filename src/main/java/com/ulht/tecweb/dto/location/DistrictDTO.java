package com.ulht.tecweb.dto.location;

import com.ulht.tecweb.dto.BaseDTO;
import jakarta.validation.constraints.NotBlank;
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
public class DistrictDTO extends BaseDTO {

    @NotBlank(message = "District name is mandatory")
    @Size(max = 255, message = "District name must be less than 255 characters")
    String name;

    List<MunicipalityDTO> municipalities;
}
