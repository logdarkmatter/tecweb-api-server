package com.ulht.tecweb.service.location;

import com.ulht.tecweb.dto.location.DistrictDTO;

import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing districts.
 */
public interface DistrictService {

    /**
     * Checks if a district exists by its ID.
     *
     * @param id the ID of the district
     * @return {@code true} if the district exists, otherwise {@code false}
     */
    boolean existsById(Long id);

    /**
     * Retrieves all districts.
     *
     * @return a list of {@link DistrictDTO} representing all districts
     */
    List<DistrictDTO> findAll();

    /**
     * Retrieves a district by its ID.
     *
     * @param id the ID of the district
     * @return an {@link Optional} containing the found district, or empty if not found
     */
    Optional<DistrictDTO> findById(Long id);

    /**
     * Saves a district. If the district has an ID, it updates the existing record;
     * otherwise, it creates a new one.
     *
     * @param districtDTO the {@link DistrictDTO} to save
     * @return the saved {@link DistrictDTO}
     */
    DistrictDTO save(DistrictDTO districtDTO);

    /**
     * Deletes a district by its ID.
     *
     * @param id the ID of the district to delete
     */
    void deleteById(Long id);
}