package com.ulht.tecweb.web.rest.location;

import com.ulht.tecweb.dto.location.DistrictDTO;
import com.ulht.tecweb.service.location.DistrictService;
import com.ulht.tecweb.web.rest.exception.BadRequestCustomException;
import com.ulht.tecweb.web.rest.exception.ConflictCustomException;
import com.ulht.tecweb.web.rest.exception.NotFoundCustomException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * REST controller for managing Districts.
 */
@RestController
@RequestMapping("/api/district")
@RequiredArgsConstructor
public class DistrictController {

    private static final Logger logger = LoggerFactory.getLogger(DistrictController.class);

    private final DistrictService districtService;

    @Operation(summary = "Get all Districts", description = "Fetches a list of all Districts")
    @GetMapping
    public ResponseEntity<List<DistrictDTO>> getAllDistricts() {
        logger.info("Fetching all Districts");
        return ResponseEntity.ok(districtService.findAll());
    }

    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Get District by ID", description = "Fetches a District by its ID")
    @PreAuthorize("hasAnyRole('USER', 'MODERATOR', 'EDU_ADMIN', 'SYS_ADMIN') and hasPermission(null, 'READ')")
    @GetMapping("/{id}")
    public ResponseEntity<DistrictDTO> getDistrictById(@PathVariable Long id) {
        logger.info("Fetching District by ID: {}", id);
        return districtService.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new NotFoundCustomException("District not found", "district", "idnotfound"));
    }

    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Create a new District", description = "Creates a new District and returns the created entity")
    @PreAuthorize("hasRole('SYS_ADMIN') and hasPermission(null, 'CREATE')")
    @PostMapping
    public ResponseEntity<DistrictDTO> createDistrict(@Valid @RequestBody DistrictDTO districtDTO) {
        logger.info("Creating new District: {}", districtDTO);

        if (!districtDTO.isNew()) {
            throw new ConflictCustomException("A new district cannot already have an ID", "district", "idexists");
        }

        DistrictDTO createdDistrict = districtService.save(districtDTO);
        return ResponseEntity.created(URI.create("/api/district/" + createdDistrict.getId()))
                .body(createdDistrict);
    }

    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Update an existing District", description = "Updates a District by ID and returns the updated entity")
    @PreAuthorize("hasRole('SYS_ADMIN') and hasPermission(null, 'UPDATE')")
    @PutMapping("/{id}")
    public ResponseEntity<DistrictDTO> updateDistrict(@PathVariable Long id, @Valid @RequestBody DistrictDTO districtDTO) {
        logger.info("Updating District: ID={}, Data={}", id, districtDTO);

        if (districtDTO.isNew() || !id.equals(districtDTO.getId())) {
            throw new BadRequestCustomException("District ID mismatch", "district", "idmismatch");
        }

        if (!districtService.existsById(id)) {
            throw new NotFoundCustomException("District not found", "district", "idnotfound");
        }

        DistrictDTO updatedDistrict = districtService.save(districtDTO);
        return ResponseEntity.ok(updatedDistrict);
    }

    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Delete a District", description = "Deletes a District by ID")
    @PreAuthorize("hasRole('SYS_ADMIN') and hasPermission(null, 'DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDistrict(@PathVariable Long id) {
        logger.info("Deleting District with ID: {}", id);

        if (!districtService.existsById(id)) {
            throw new NotFoundCustomException("District not found", "district", "idnotfound");
        }

        districtService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
