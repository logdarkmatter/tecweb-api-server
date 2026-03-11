package com.ulht.tecweb.converter.user;

import com.ulht.tecweb.domain.user.PermissionEntity;
import com.ulht.tecweb.domain.user.UserEntity;
import com.ulht.tecweb.dto.user.AccountDTO;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserEntityToAccountDTOConverter implements Converter<UserEntity, AccountDTO> {

    @Override
    public AccountDTO convert(UserEntity source) {
        return AccountDTO.builder()
                .userId(source.getId())
                .userName(source.getUserName())
                .institutionId(source.getInstitutionId())
                .consentCode(String.valueOf(source.getConsentCode()))
                .consentCodeExpirationDate(source.getConsentCodeExpirationDate())
                .firstName(source.getFirstName())
                .lastName(source.getLastName())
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
