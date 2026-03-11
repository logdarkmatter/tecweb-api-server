package com.ulht.tecweb.web.rest.user.auth;

import com.ulht.tecweb.dto.user.auth.AuthenticationRequestDTO;
import com.ulht.tecweb.dto.user.auth.AuthenticationResponseDTO;
import com.ulht.tecweb.dto.user.auth.PasswordChangeDTO;
import com.ulht.tecweb.dto.user.auth.RefreshTokenRequestDTO;
import com.ulht.tecweb.security.CustomUserDetails;
import com.ulht.tecweb.security.jwt.JwtTokenUtil;
import com.ulht.tecweb.service.user.UserService;
import com.ulht.tecweb.service.user.auth.CustomUserDetailsService;
import com.ulht.tecweb.web.rest.exception.BadRequestCustomException;
import io.jsonwebtoken.ExpiredJwtException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * REST controller for managing user authentication and authorization.
 * <p>
 * This controller handles user login, token generation, password change, and logout operations.
 * </p>
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private static final Logger logger = LoggerFactory.getLogger(AuthenticationController.class);

    private final AuthenticationManager authenticationManager;
    private final JwtTokenUtil jwtTokenUtil;
    private final CustomUserDetailsService userDetailsService;
    private final UserService userService;

    @Operation(summary = "Authenticate user and generate JWT token", description = "Authenticates the user and returns a JWT token")
    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponseDTO> authenticate(@RequestBody AuthenticationRequestDTO authenticationRequest) {
        logger.info("Attempting to authenticate user: {}", authenticationRequest.getUsername());

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authenticationRequest.getUsername(), authenticationRequest.getPassword())
            );
        } catch (BadCredentialsException e) {
            logger.warn("Authentication failed for user: {} - Invalid credentials", authenticationRequest.getUsername());
            throw e;
        }

        final CustomUserDetails userDetails = userDetailsService.loadUserByUsername(authenticationRequest.getUsername());
        logger.info("User authenticated successfully: {}", userDetails.getUsername());

        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("roles", userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList()));
        extraClaims.put("permissions", userDetails.getPermissions());
        extraClaims.put("userId", userDetails.getUserId());

        final String jwtToken = jwtTokenUtil.generateToken(extraClaims, userDetails);
        final String refreshToken = jwtTokenUtil.generateRefreshToken(userDetails);
        logger.info("JWT Token generated for user: {}", userDetails.getUsername());

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBearerAuth(jwtToken);

        return new ResponseEntity<>(new AuthenticationResponseDTO(jwtToken, refreshToken), httpHeaders, HttpStatus.OK);
    }

    @Operation(summary = "Refresh JWT token", description = "Generates a new JWT token when the old one is expired")
    @PostMapping("/refresh")
    public ResponseEntity<AuthenticationResponseDTO> refreshToken(@RequestBody RefreshTokenRequestDTO request) {
        logger.info("Attempting to refresh JWT token");

        String refreshToken = request.getRefreshToken();
        if (refreshToken.isEmpty()) {
            throw new BadRequestCustomException("Refresh token is required", "Authentication", "missingToken");
        }

        try {
            String username = jwtTokenUtil.getUsernameFromToken(refreshToken);
            CustomUserDetails userDetails = userDetailsService.loadUserByUsername(username);

            if (!jwtTokenUtil.isTokenValid(refreshToken, userDetails)) {
                throw new BadRequestCustomException("Invalid refresh token", "Authentication", "invalidToken");
            }

            Map<String, Object> extraClaims = new HashMap<>();
            extraClaims.put("roles", userDetails.getAuthorities());
            extraClaims.put("permissions", userDetails.getPermissions());
            extraClaims.put("userId", userDetails.getUserId());

            String newAccessToken = jwtTokenUtil.generateToken(extraClaims, userDetails);
            String newRefreshToken = jwtTokenUtil.generateRefreshToken(userDetails);

            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.setBearerAuth(newAccessToken);

            return new ResponseEntity<>(new AuthenticationResponseDTO(newAccessToken, newRefreshToken), httpHeaders, HttpStatus.OK);
        } catch (ExpiredJwtException e) {
            throw new BadRequestCustomException("Refresh token has expired, please log in again", "Authentication", "expiredToken");
        }
    }

    @Operation(summary = "Change user password", description = "Changes the user's password")
    @PreAuthorize("hasAnyRole('USER', 'MODERATOR', 'EDU_ADMIN', 'SYS_ADMIN') and hasPermission(null, 'UPDATE')")
    @PostMapping("/change-password")
    public ResponseEntity<Void> passwordChange(@RequestBody @Valid PasswordChangeDTO passwordChangeDTO) {
        logger.info("Requesting password change");

        userService.changePassword(passwordChangeDTO);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/authenticated")
    public boolean isAuthenticated() {
        logger.info("Attempting to check if user is authenticated");
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.isAuthenticated() && !(authentication instanceof AnonymousAuthenticationToken);
    }

    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Logout user", description = "Invalidates the JWT token and logs the user out")
    @PreAuthorize("hasAnyRole('USER', 'MODERATOR', 'EDU_ADMIN', 'SYS_ADMIN') and hasPermission(null, 'UPDATE')")
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) {
        logger.info("Logging out user");

        String jwtToken = request.getHeader("Authorization");
        if (jwtToken != null && jwtToken.startsWith("Bearer ")) {
            jwtToken = jwtToken.substring(7);  // Remove "Bearer " prefix
            logger.info("JWT token received for logout: {}", jwtToken);

            return ResponseEntity.ok("User logged out successfully");
        } else {
            logger.warn("Invalid JWT token format");
            throw new BadRequestCustomException("Invalid JWT token", "Authentication", "invalidToken");
        }
    }

}
