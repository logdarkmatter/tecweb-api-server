package com.ulht.tecweb.converter.user;

import com.ulht.tecweb.domain.user.PermissionEntity;
import com.ulht.tecweb.domain.user.UserEntity;
import com.ulht.tecweb.dto.user.UserDTO;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserEntityToUserDTOConverter implements Converter<UserEntity, UserDTO> {

    @Override
    public UserDTO convert(UserEntity source) {
        return UserDTO.builder()
                .id(source.getId())
                .createdBy(source.getCreatedBy())
                .createdDate(source.getCreatedDate())
                .lastModifiedBy(source.getLastModifiedBy())
                .lastModifiedDate(source.getLastModifiedDate())
                .institutionId(source.getInstitutionId())
                .userName(source.getUserName())
                .passwordHash(source.getPasswordHash())
                .consentCode(String.valueOf(source.getConsentCode()))
                .consentCodeExpirationDate(source.getConsentCodeExpirationDate())
                .firstName(source.getFirstName())
                .lastName(source.getLastName())
                .email(source.getEmail())
                .dateOfBirth(source.getDateOfBirth())
                .genderType(source.getGenderType())
                .langKeyType(source.getLangKeyType())
                .activated(source.getActivated())
                .lastLogin(source.getLastLogin())
                .roles(source.getRoles().stream()
                        .map(userRoleEntity -> userRoleEntity.getRole().getRole())
                        .collect(Collectors.toList()))
                .permissions(source.getRoles().stream()
                        .flatMap(role -> role.getRole().getPermissions().stream())
                        .map(PermissionEntity::getPermission)
                        .distinct()
                        .collect(Collectors.toList())).build();
    }
}
