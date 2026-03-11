package com.ulht.tecweb.service.user;

import com.ulht.tecweb.domain.user.RoleEntity;
import com.ulht.tecweb.domain.user.UserEntity;
import com.ulht.tecweb.domain.user.UserRoleEntity;
import com.ulht.tecweb.dto.enums.RoleType;
import com.ulht.tecweb.dto.user.AccountDTO;
import com.ulht.tecweb.dto.user.AdminUserDTO;
import com.ulht.tecweb.dto.user.UserDTO;
import com.ulht.tecweb.dto.user.UserRegistrationRequestDTO;
import com.ulht.tecweb.dto.user.auth.PasswordChangeDTO;
import com.ulht.tecweb.repository.user.RoleRepository;
import com.ulht.tecweb.repository.user.UserRepository;
import com.ulht.tecweb.security.SecurityUtils;
import com.ulht.tecweb.web.rest.exception.BadRequestCustomException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.convert.ConversionService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
    private static final SecureRandom random = new SecureRandom();
    private static final String BASE_PREFIX_LOGIN = "t";

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;
    private final ConversionService conversionService;

    /**
     * Generates a login name based on the current timestamp and a random number.
     */
    private static String generateLoginName() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMddHHmm"));
        int randomNumber = random.nextInt(900) + 100;
        return BASE_PREFIX_LOGIN + timestamp + randomNumber;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id) {
        boolean exists = userRepository.existsById(id);
        logger.info("Checking existence of user with ID {}: {}", id, exists);
        return exists;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        boolean exists = userRepository.existsByEmailIgnoreCase(email);
        logger.info("Checking existence of user with email {}: {}", email, exists);
        return exists;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByUserName(String userName) {
        boolean exists = userRepository.existsByUserNameIgnoreCase(userName);
        logger.info("Checking existence of user with username {}: {}", userName, exists);
        return exists;
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> findAll() {
        logger.info("Fetching all users");
        return userRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserDTO> findById(Long id) {
        logger.info("Fetching user by ID: {}", id);
        return userRepository.findById(id)
                .map(this::convertToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> findAllById(List<Long> ids) {
        logger.info("Fetching users by IDs: {}", ids);
        return userRepository.findAllById(ids).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserDTO> findByEmail(String email) {
        logger.info("Fetching user by email: {}", email);
        return userRepository.findOneByEmailIgnoreCase(email)
                .map(this::convertToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserDTO> findByUserName(String userName) {
        logger.info("Fetching user by username: {}", userName);
        return userRepository.findOneByUserNameWithRoles(userName)
                .map(this::convertToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AccountDTO> findCurrentUser() {
        logger.info("Fetching user with the current session");
        return SecurityUtils.getCurrentUserName().flatMap(userRepository::findOneByUserNameWithRoles).map(this::convertToAccountDTO);
    }

    @Override
    @Transactional
    public AdminUserDTO save(AdminUserDTO adminUserDTO) {
        logger.info("Saving user: {}", adminUserDTO);

        UserEntity newUser = createUserEntityForAdminCreate(adminUserDTO);

        Set<UserRoleEntity> newRoles = handleRoles(newUser, adminUserDTO.getRoles());
        if (newRoles.isEmpty()) {
            throw new BadRequestCustomException("No roles found for user, cannot save", "user", "noroles");
        }
        newUser.getRoles().addAll(newRoles);

        return convertToAdminUserDTO(userRepository.save(newUser));
    }

    private UserEntity createUserEntityForAdminCreate(AdminUserDTO adminUserDTO) {
        return UserEntity.builder()
                .institutionId(adminUserDTO.getInstitutionId())
                .userName(generateLoginName())
                .passwordHash(passwordEncoder.encode(adminUserDTO.getPassword()))
                .consentCode(UUID.randomUUID())
                .consentCodeExpirationDate(determineConsentExpiration(adminUserDTO))
                .firstName(adminUserDTO.getFirstName())
                .lastName(adminUserDTO.getLastName())
                .email(Optional.ofNullable(adminUserDTO.getEmail())
                        .map(String::toLowerCase)
                        .orElse(null))
                .dateOfBirth(adminUserDTO.getDateOfBirth())
                .genderType(adminUserDTO.getGenderType())
                .langKeyType(adminUserDTO.getLangKeyType())
                .activated(adminUserDTO.getActivated())
                .build();
    }

    @Override
    @Transactional
    public Optional<AdminUserDTO> updateUser(AdminUserDTO adminUserDTO) {
        logger.info("Updating user: {}", adminUserDTO);
        return Optional.of(userRepository.findById(adminUserDTO.getId()))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(user -> {
                    user.setInstitutionId(adminUserDTO.getInstitutionId());
                    if (adminUserDTO.getConsentCodeExpirationDate() != null) {
                        user.setConsentCodeExpirationDate(adminUserDTO.getConsentCodeExpirationDate());
                    }
                    user.setFirstName(adminUserDTO.getFirstName());
                    user.setLastName(adminUserDTO.getLastName());
                    if (adminUserDTO.getEmail() != null) {
                        user.setEmail(adminUserDTO.getEmail().toLowerCase());
                    }
                    user.setDateOfBirth(adminUserDTO.getDateOfBirth());
                    user.setGenderType(adminUserDTO.getGenderType());
                    user.setLangKeyType(adminUserDTO.getLangKeyType());
                    user.setActivated(adminUserDTO.getActivated());

                    Set<UserRoleEntity> updatedRoles = handleRoles(user, adminUserDTO.getRoles());
                    if (updatedRoles.isEmpty()) {
                        throw new BadRequestCustomException("No roles found for user, cannot save", "user", "noroles");
                    }
                    user.getRoles().clear();
                    user.getRoles().addAll(updatedRoles);
                    return userRepository.save(user);
                })
                .map(this::convertToAdminUserDTO);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        logger.info("Deleting user by ID: {}", id);
        userRepository.deleteById(id);
    }

    @Override
    @Transactional
    public AccountDTO registerNewUser(UserRegistrationRequestDTO registrationRequest) {
        logger.info("Attempting to register user {}", registrationRequest);

        UserEntity newUser = createUserEntityForRegistration(registrationRequest);

        Set<UserRoleEntity> newRoles = handleRoles(newUser, List.of(RoleType.USER));
        if (newRoles.isEmpty()) {
            throw new BadRequestCustomException("No roles found for user, cannot save", "user", "noroles");
        }
        newUser.getRoles().addAll(newRoles);

        UserEntity savedEntity = userRepository.save(newUser);

        return convertToAccountDTO(savedEntity);
    }

    private UserEntity createUserEntityForRegistration(UserRegistrationRequestDTO registrationRequest) {
        return UserEntity.builder()
                .institutionId(registrationRequest.getInstitutionId())
                .userName(generateLoginName())
                .passwordHash(passwordEncoder.encode(registrationRequest.getPassword()))
                .firstName(registrationRequest.getFirstName())
                .lastName(registrationRequest.getLastName())
                .email(Optional.ofNullable(registrationRequest.getEmail())
                        .map(String::toLowerCase)
                        .orElse(null))
                .dateOfBirth(registrationRequest.getDateOfBirth())
                .genderType(registrationRequest.getGenderType())
                .langKeyType(registrationRequest.getLangKeyType())
                .activated(Boolean.TRUE)
                .consentCode(UUID.randomUUID())
                .consentCodeExpirationDate(LocalDateTime.now().plusMonths(3).toInstant(ZoneOffset.UTC))
                .build();
    }

    @Override
    @Transactional
    public void changePassword(PasswordChangeDTO passwordChangeDTO) {
        logger.info("Attempting to change password: {}", passwordChangeDTO);
        SecurityUtils.getCurrentUserName()
                .flatMap(userRepository::findByUserNameIgnoreCase)
                .ifPresent(user -> {
                    String currentEncryptedPassword = user.getPasswordHash();
                    if (!passwordEncoder.matches(passwordChangeDTO.getCurrentPassword(), currentEncryptedPassword)) {
                        throw new BadRequestCustomException("Current password is incorrect", "user", "incorrectpassword");
                    }
                    String encryptedPassword = passwordEncoder.encode(passwordChangeDTO.getNewPassword());
                    user.setPasswordHash(encryptedPassword);
                    userRepository.save(user);
                    logger.info("Password changed for user: {}", user.getUserName());
                });
    }

    /**
     * Determines the consent expiration date based on user roles.
     */
    private Instant determineConsentExpiration(AdminUserDTO adminUserDTO) {
        boolean hasSysAdminRole = adminUserDTO.getRoles().stream()
                .anyMatch(RoleType.SYS_ADMIN::equals);

        if (hasSysAdminRole) {
            return null;
        }

        return Optional.ofNullable(adminUserDTO.getConsentCodeExpirationDate())
                .orElse(LocalDateTime.now().plusYears(1).toInstant(ZoneOffset.UTC));
    }

    private UserEntity handleUserSave(UserDTO userDTO) {
        UserEntity entity = convertToEntity(userDTO);

        Set<UserRoleEntity> roles = handleRoles(entity, userDTO.getRoles());
        if (roles.isEmpty()) {
            throw new BadRequestCustomException("No roles found for user, cannot save", "user", "noroles");
        }
        entity.setRoles(roles);

        return userRepository.save(entity);
    }

    private Set<UserRoleEntity> handleRoles(UserEntity user, List<RoleType> roles) {
        return roles.stream()
                .distinct()
                .map(roleRepository::findByRole)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(roleEntity -> convertToUserRoleEntity(user, roleEntity))
                .collect(Collectors.toSet());
    }

    private UserRoleEntity convertToUserRoleEntity(UserEntity user, RoleEntity roleEntity) {
        return user.getRoles().stream()
                .filter(r -> r.getRole().equals(roleEntity))
                .findFirst()
                .<UserRoleEntity>map(role -> UserRoleEntity.builder()
                        .id(role.getId())
                        .createdBy(role.getCreatedBy())
                        .createdDate(role.getCreatedDate())
                        .lastModifiedBy(role.getLastModifiedBy())
                        .lastModifiedDate(role.getLastModifiedDate())
                        .user(user)
                        .role(roleEntity)
                        .build())
                .orElseGet(() -> UserRoleEntity.builder()
                        .user(user)
                        .role(roleEntity)
                        .build());
    }

    private UserDTO convertToDTO(UserEntity entity) {
        UserDTO dto = conversionService.convert(entity, UserDTO.class);
        if (dto == null) {
            throw new BadRequestCustomException("User DTO conversion failed", "user", "conversionfailed");
        }
        return dto;
    }

    private UserEntity convertToEntity(UserDTO dto) {
        UserEntity entity = conversionService.convert(dto, UserEntity.class);
        if (entity == null) {
            throw new BadRequestCustomException("User Entity conversion failed", "user", "conversionfailed");
        }
        return entity;
    }

    private AdminUserDTO convertToAdminUserDTO(UserEntity entity) {
        AdminUserDTO dto = conversionService.convert(entity, AdminUserDTO.class);
        if (dto == null) {
            throw new BadRequestCustomException("AdminUserDTO conversion failed", "user", "conversionfailed");
        }
        return dto;
    }

    private AccountDTO convertToAccountDTO(UserEntity entity) {
        AccountDTO dto = conversionService.convert(entity, AccountDTO.class);
        if (dto == null) {
            throw new BadRequestCustomException("AccountDTO conversion failed", "user", "conversionfailed");
        }
        return dto;
    }
}
