package com.ulht.tecweb.repository.user;

import com.ulht.tecweb.domain.user.RoleEntity;
import com.ulht.tecweb.dto.enums.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, Long> {

    Optional<RoleEntity> findByRole(@Param("role") RoleType role);
}
