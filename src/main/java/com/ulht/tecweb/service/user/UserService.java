package com.ulht.tecweb.service.user;

import com.ulht.tecweb.dto.user.AccountDTO;
import com.ulht.tecweb.dto.user.AdminUserDTO;
import com.ulht.tecweb.dto.user.UserDTO;
import com.ulht.tecweb.dto.user.UserRegistrationRequestDTO;
import com.ulht.tecweb.dto.user.auth.PasswordChangeDTO;

import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing users.
 */
public interface UserService {

    /**
     * Checks if a user exists by its ID.
     *
     * @param id the ID of the user
     * @return {@code true} if the user exists, otherwise {@code false}
     */
    boolean existsById(Long id);

    /**
     * Checks if a user exists by its email.
     *
     * @param email the email of the user
     * @return {@code true} if the user exists, otherwise {@code false}
     */
    boolean existsByEmail(String email);

    /**
     * Checks if a user exists by its username.
     *
     * @param username the username of the user
     * @return {@code true} if the user exists, otherwise {@code false}
     */
    boolean existsByUserName(String username);

    /**
     * Retrieves all users.
     *
     * @return a list of {@link UserDTO} representing all users
     */
    List<UserDTO> findAll();

    /**
     * Retrieves a user by its ID.
     *
     * @param id the ID of the user
     * @return an {@link Optional} containing the found user, or empty if not found
     */
    Optional<UserDTO> findById(Long id);

    /**
     * Retrieves a list of users by their IDs.
     *
     * @param ids the list of user IDs
     * @return a list of {@link UserDTO} representing the found users
     */
    List<UserDTO> findAllById(List<Long> ids);


    /**
     * Retrieves the user with the current session.
     *
     * @return an {@link Optional} containing the found user, or empty if not found
     */
    Optional<AccountDTO> findCurrentUser();

    /**
     * Retrieves a user by its email.
     *
     * @param email the email of the user
     * @return an {@link Optional} containing the found user, or empty if not found
     */
    Optional<UserDTO> findByEmail(String email);

    /**
     * Retrieves a user by its username.
     *
     * @param userName the username of the user
     * @return an {@link Optional} containing the found user, or empty if not found
     */
    Optional<UserDTO> findByUserName(String userName);

    /**
     * Saves a user. If the user has an ID, it updates the existing record;
     * otherwise, it creates a new one.
     *
     * @param adminUserDTO the {@link AdminUserDTO} to save
     * @return the saved {@link AdminUserDTO}
     */
    AdminUserDTO save(AdminUserDTO adminUserDTO);

    /**
     * Updates an existing user.
     *
     * @param adminUserDTO the {@link AdminUserDTO} to update
     * @return the updated {@link AdminUserDTO}
     */
    Optional<AdminUserDTO> updateUser(AdminUserDTO adminUserDTO);

    /**
     * Deletes a user by its ID.
     *
     * <p><b>Note:</b> Consider handling related entities before deletion
     * to prevent constraint violations.</p>
     *
     * @param id the ID of the user to delete
     */
    void deleteById(Long id);


    /**
     * Register a new user.
     *
     * <p><b>Note:</b> This method is used to register a new user and create a JWT token.</p>
     *
     * @param registrationRequest the {@link UserRegistrationRequestDTO} containing the user registration data
     */
    AccountDTO registerNewUser(UserRegistrationRequestDTO registrationRequest);

    /**
     * Change the password of a user.
     *
     * <p><b>Note:</b> This method is used to change the password of a user.</p>
     *
     * @param passwordChangeDTO the {@link PasswordChangeDTO} containing the user password change data
     */
    void changePassword(PasswordChangeDTO passwordChangeDTO);
}
