package com.ulht.tecweb.repository.user;

import com.ulht.tecweb.domain.user.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    boolean existsByUserNameIgnoreCase(String username);

    boolean existsByEmailIgnoreCase(String email);

    Optional<UserEntity> findOneByEmailIgnoreCase(String email);

    @Query("SELECT u FROM UserEntity u " +
            "JOIN FETCH u.roles ur " +
            "JOIN FETCH ur.role r " +
            "LEFT JOIN FETCH r.permissions p " +
            "WHERE u.userName = :userName")
    Optional<UserEntity> findOneByUserNameWithRoles(@Param("userName") String userName);

    Optional<UserEntity> findByUserNameIgnoreCase(String userName);

    @Query("SELECT u FROM UserEntity u WHERE u.consentCodeExpirationDate IS NOT NULL AND u.consentCodeExpirationDate < :currentDate AND u.activated = true")
    List<UserEntity> findUsersWithExpiredConsentCodes(@Param("currentDate") Instant currentDate);
}
