package com.ulht.tecweb.converter.user;

import com.ulht.tecweb.domain.user.UserEntity;
import com.ulht.tecweb.dto.user.UserDTO;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
public class UserDTOToUserEntityConverter implements Converter<UserDTO, UserEntity> {

    @Override
    public UserEntity convert(UserDTO source) {
        return UserEntity.builder()
                .id(source.getId())
                .createdBy(source.getCreatedBy())
                .createdDate(source.getCreatedDate())
                .lastModifiedBy(source.getLastModifiedBy())
                .lastModifiedDate(source.getLastModifiedDate())
                .institutionId(source.getInstitutionId())
                .userName(source.getUserName())
                //.passwordHash(source.getPasswordHash())
                .consentCode(UUID.fromString(source.getConsentCode()))
                .consentCodeExpirationDate(source.getConsentCodeExpirationDate())
                .firstName(source.getFirstName())
                .lastName(source.getLastName())
                .email(source.getEmail())
                .dateOfBirth(source.getDateOfBirth())
                .genderType(source.getGenderType())
                .langKeyType(source.getLangKeyType())
                .activated(source.getActivated())
                .lastLogin(source.getLastLogin())
                .build();
    }
}
