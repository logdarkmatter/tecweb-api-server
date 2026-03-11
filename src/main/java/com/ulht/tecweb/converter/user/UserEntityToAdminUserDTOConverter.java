package com.ulht.tecweb.converter.user;

import com.ulht.tecweb.domain.user.PermissionEntity;
import com.ulht.tecweb.domain.user.UserEntity;
import com.ulht.tecweb.dto.user.AdminUserDTO;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserEntityToAdminUserDTOConverter implements Converter<UserEntity, AdminUserDTO> {

    @Override
    public AdminUserDTO convert(UserEntity source) {
        return AdminUserDTO.builder()
                .id(source.getId())
                .userName(source.getUserName())
                .institutionId(source.getInstitutionId())
                .consentCode(String.valueOf(source.getConsentCode()))
                .consentCodeExpirationDate(source.getConsentCodeExpirationDate())
                .firstName(source.getFirstName())
                .lastName(source.getLastName())
                .email(source.getEmail())
                .dateOfBirth(source.getDateOfBirth())
                .genderType(source.getGenderType())
                .langKeyType(source.getLangKeyType())
                .activated(source.getActivated())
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
