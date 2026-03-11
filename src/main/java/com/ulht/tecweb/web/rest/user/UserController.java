package com.ulht.tecweb.web.rest.user;

import com.ulht.tecweb.dto.user.AccountDTO;
import com.ulht.tecweb.dto.user.AdminUserDTO;
import com.ulht.tecweb.dto.user.UserDTO;
import com.ulht.tecweb.dto.user.UserRegistrationRequestDTO;
import com.ulht.tecweb.service.user.UserService;
import com.ulht.tecweb.web.rest.exception.BadRequestCustomException;
import com.ulht.tecweb.web.rest.exception.ConflictCustomException;
import com.ulht.tecweb.web.rest.exception.NotFoundCustomException;
import io.netty.util.internal.StringUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing users.
 * <p>
 * This controller provides endpoints for creating, updating, deleting, and retrieving user information.
 * It also includes endpoints for user registration and fetching users by session ID.
 */
@RestController
@RequestMapping("/api/user")
@Validated
@RequiredArgsConstructor
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Get all Users", description = "Fetches a list of all Users")
    @PreAuthorize("hasRole('SYS_ADMIN') and hasPermission(null, 'READ')")
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        logger.info("Fetching all Users");
        return ResponseEntity.ok(userService.findAll());
    }

    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Get User by ID", description = "Fetches a User by its ID")
    @PreAuthorize("hasRole('SYS_ADMIN') and hasPermission(null, 'READ')")
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        logger.info("Fetching User by ID: {}", id);
        return userService.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new NotFoundCustomException("User not found", "user", "idnotfound"));
    }

    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Get user with the current session", description = "Fetches the user with the current session")
    @GetMapping("/account")
    public ResponseEntity<AccountDTO> getCurrentUser() {
        logger.info("Fetch user with the current session");
        AccountDTO user = userService.findCurrentUser().orElseThrow(() -> new NotFoundCustomException("User account could not be found", "user", "useraccountnotfound"));
        return ResponseEntity.ok(user);
    }

    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Create a new User", description = "Creates a new User and returns the created entity")
    @PreAuthorize("hasRole('SYS_ADMIN') and hasPermission(null, 'CREATE')")
    @PostMapping
    public ResponseEntity<AdminUserDTO> createUser(@RequestBody @Valid AdminUserDTO adminUserDTO) {
        logger.info("Creating new User: {}", adminUserDTO);

        if (!adminUserDTO.isNew()) {
            throw new ConflictCustomException("A new user cannot already have an ID", "user", "idexists");
        } else if (userService.findByEmail(adminUserDTO.getEmail()).isPresent()) {
            throw new ConflictCustomException("User with this email already exists", "user", "emailexists");
        } else if (userService.findByUserName(adminUserDTO.getUserName().toLowerCase()).isPresent()) {
            throw new ConflictCustomException("User with this username already exists", "user", "usernameexists");
        } else {
            AdminUserDTO createdUser = userService.save(adminUserDTO);
            return ResponseEntity.created(URI.create("/api/user/" + createdUser.getId()))
                    .body(createdUser);
        }
    }

    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Update an existing User", description = "Updates a User by ID and returns the updated entity")
    @PreAuthorize("hasRole('SYS_ADMIN') and hasPermission(null, 'UPDATE')")
    @PutMapping("/{id}")
    public ResponseEntity<AdminUserDTO> updateUser(@PathVariable Long id, @Valid @RequestBody AdminUserDTO adminUserDTO) {
        logger.info("Updating User: ID={}, Data={}", id, adminUserDTO);

        if (adminUserDTO.isNew() || !id.equals(adminUserDTO.getId())) {
            throw new ConflictCustomException("User ID mismatch", "user", "idmismatch");
        }

        if (!userService.existsById(id)) {
            throw new NotFoundCustomException("User not found", "user", "idnotfound");
        }

        Optional<UserDTO> existingUser = userService.findByUserName(adminUserDTO.getUserName().toLowerCase());
        if (existingUser.isPresent() && (!existingUser.orElseThrow().getId().equals(adminUserDTO.getId()))) {
            throw new BadRequestCustomException("Username already exist", "user", "usernameexists");
        }

        if (adminUserDTO.getEmail() != null) {
            existingUser = userService.findByEmail(adminUserDTO.getEmail());
            if (existingUser.isPresent() && (!existingUser.orElseThrow().getId().equals(adminUserDTO.getId()))) {
                throw new BadRequestCustomException("Email already exist", "user", "emailexists");
            }
        }

        return userService.updateUser(adminUserDTO)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new BadRequestCustomException("User not found", "user", "idnotfound"));
    }

    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Delete a User", description = "Deletes a User by ID")
    @PreAuthorize("hasRole('SYS_ADMIN') and hasPermission(null, 'DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        logger.info("Deleting User with ID: {}", id);

        if (!userService.existsById(id)) {
            throw new NotFoundCustomException("User not found", "user", "idnotfound");
        }

        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Register a new user", description = "Registers a new user and creates a JWT token")
    @PostMapping("/register")
    public ResponseEntity<AccountDTO> registerNewUser(@Valid @RequestBody UserRegistrationRequestDTO registrationRequest) {
        logger.info("Attempting to register user: {}", registrationRequest);

        if (!StringUtil.isNullOrEmpty(registrationRequest.getEmail()) && userService.existsByEmail(registrationRequest.getEmail())) {
            throw new BadRequestCustomException("Email already taken", "user", "emailtaken");
        }

        return Optional.ofNullable(userService.registerNewUser(registrationRequest))
                .map(user -> ResponseEntity.created(URI.create("/api/user/" + user.getUserId()))
                        .body(user))
                .orElseThrow(() -> new BadRequestCustomException("User registration failed", "user", "registration_failed"));
    }
}
