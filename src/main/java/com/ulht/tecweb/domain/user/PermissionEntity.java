package com.ulht.tecweb.domain.user;

import com.ulht.tecweb.domain.BaseEntity;
import com.ulht.tecweb.dto.enums.PermissionType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@Entity
@Table(name = "permissions")
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PermissionEntity extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "permission", nullable = false, unique = true)
    PermissionType permission;

    @Column(name = "description")
    String description;
}
