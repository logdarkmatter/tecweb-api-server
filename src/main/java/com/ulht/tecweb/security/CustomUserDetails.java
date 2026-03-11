package com.ulht.tecweb.security;

import com.ulht.tecweb.dto.enums.PermissionType;
import com.ulht.tecweb.dto.user.UserDTO;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@AllArgsConstructor
public class CustomUserDetails implements UserDetails {

    private final UserDTO user;

    public Long getUserId() {
        return user.getId();
    }

    public List<String> getPermissions() {
        return Optional.ofNullable(user.getPermissions())
                .orElse(Collections.emptyList())
                .stream()
                .map(PermissionType::getDescription)
                .collect(Collectors.toList());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> roles = Optional.ofNullable(user.getRoles())
                .orElse(Collections.emptyList())
                .stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getDescription()))
                .collect(Collectors.toList());

        List<GrantedAuthority> permissions = Optional.ofNullable(user.getPermissions())
                .orElse(Collections.emptyList())
                .stream()
                .map(permission -> new SimpleGrantedAuthority(permission.getDescription()))
                .collect(Collectors.toList());

        roles.addAll(permissions);
        return roles;
    }

    @Override
    public String getPassword() {
        return user.getPasswordHash();
    }

    @Override
    public String getUsername() {
        return user.getUserName();
    }

    @Override
    public boolean isEnabled() {
        return this.user.getActivated();
    }
}