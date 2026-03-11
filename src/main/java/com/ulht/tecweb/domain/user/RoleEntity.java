package com.ulht.tecweb.domain.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ulht.tecweb.domain.BaseEntity;
import com.ulht.tecweb.dto.enums.RoleType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "roles")
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleEntity extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, unique = true, length = 50)
    RoleType role;

    @Column(name = "description")
    String description;

    @JsonIgnore
    @Builder.Default
    @ManyToMany(cascade = {CascadeType.PERSIST})
    @JoinTable(name = "roles_permissions",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id"))
    Set<PermissionEntity> permissions = new HashSet<>();
}
