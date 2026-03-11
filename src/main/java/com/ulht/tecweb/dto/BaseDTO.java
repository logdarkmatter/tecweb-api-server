package com.ulht.tecweb.dto;

import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public abstract class BaseDTO implements Serializable {

    @Serial
    @Builder.Default
    private static final long serialVersionUID = 832102912839102L; // Properly generated UID

    Long id;

    @Size(max = 255, message = "Created by must be less than 255 characters")
    String createdBy;

    @Builder.Default
    Instant createdDate = Instant.now();

    @Size(max = 255, message = "Last modified by must be less than 255 characters")
    String lastModifiedBy;

    @Builder.Default
    Instant lastModifiedDate = Instant.now();

    public boolean isNew() {
        return id == null;
    }
}
