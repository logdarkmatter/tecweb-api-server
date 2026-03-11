package com.ulht.tecweb.domain.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ulht.tecweb.domain.BaseEntity;
import com.ulht.tecweb.dto.enums.GenderType;
import com.ulht.tecweb.dto.enums.LangKeyType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "t_user")
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserEntity extends BaseEntity {

    @Column(name = "institution_id", nullable = false)
    Long institutionId;

    @Column(name = "user_name", nullable = false, unique = true)
    String userName;

    @Column(name = "password_hash", nullable = false)
    String passwordHash;

    @Column(name = "consent_code", nullable = false)
    UUID consentCode;

    @Column(name = "consent_code_expiration_date")
    Instant consentCodeExpirationDate;

    @Column(name = "first_name")
    String firstName;

    @Column(name = "last_name")
    String lastName;

    @Column(name = "email", unique = true)
    String email;

    @Column(name = "date_of_birth")
    LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender_type", length = 10)
    GenderType genderType;

    @Enumerated(EnumType.STRING)
    @Column(name = "lang_key_type", nullable = false, length = 10)
    LangKeyType langKeyType;

    @Column(name = "activated", nullable = false)
    Boolean activated;

    @Column(name = "last_login")
    Instant lastLogin;

    @JsonIgnore
    @Builder.Default
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    Set<UserRoleEntity> roles = new HashSet<>();
}
