package com.ulht.tecweb.service.user.auth;

import com.ulht.tecweb.domain.user.UserEntity;
import com.ulht.tecweb.dto.user.UserDTO;
import com.ulht.tecweb.repository.user.UserRepository;
import com.ulht.tecweb.security.CustomUserDetails;
import com.ulht.tecweb.web.rest.exception.BadRequestCustomException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.ConversionService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger logger = Logger.getLogger(CustomUserDetailsService.class.getName());

    private final UserRepository userRepository;
    private final ConversionService conversionService;

    @Override
    public CustomUserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.info("Attempting to load user by username: " + username);

        UserEntity user = userRepository.findOneByUserNameWithRoles(username)
                .orElseThrow(() -> {
                    logger.warning("User not found with username: " + username);
                    return new UsernameNotFoundException("User not found with username {} " + username);
                });

        if (!user.getActivated()) {
            logger.warning("User not activated: " + username);
            throw new BadRequestCustomException("User not activated: " + username, "user", "notactivated");
        }

        user.setLastLogin(Instant.now());
        userRepository.save(user);

        return new CustomUserDetails(convertToDTO(user));
    }

    private UserDTO convertToDTO(UserEntity entity) {
        UserDTO dto = conversionService.convert(entity, UserDTO.class);
        if (dto == null) {
            throw new BadRequestCustomException("User DTO conversion failed", "user", "conversionfailed");
        }
        return dto;
    }
}