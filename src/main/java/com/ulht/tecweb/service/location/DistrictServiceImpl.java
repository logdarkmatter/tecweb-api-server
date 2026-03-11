package com.ulht.tecweb.service.location;

import com.ulht.tecweb.domain.location.DistrictEntity;
import com.ulht.tecweb.dto.location.DistrictDTO;
import com.ulht.tecweb.repository.location.DistrictRepository;
import com.ulht.tecweb.web.rest.exception.BadRequestCustomException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.convert.ConversionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DistrictServiceImpl implements DistrictService {

    private static final Logger logger = LoggerFactory.getLogger(DistrictServiceImpl.class);

    private final DistrictRepository districtRepository;
    private final ConversionService conversionService;

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id) {
        boolean exists = districtRepository.existsById(id);
        logger.info("Checking existence of District with ID {}: {}", id, exists);
        return exists;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DistrictDTO> findAll() {
        logger.info("Fetching all Districts");
        return districtRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DistrictDTO> findById(Long id) {
        logger.info("Fetching District by ID: {}", id);
        return districtRepository.findById(id)
                .map(this::convertToDTO);
    }

    @Override
    @Transactional
    public DistrictDTO save(DistrictDTO districtDTO) {
        logger.info("Saving District: {}", districtDTO);

        DistrictEntity entity = convertToEntity(districtDTO);

        DistrictEntity savedEntity = districtRepository.save(entity);
        return convertToDTO(savedEntity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        logger.info("Deleting District by ID: {}", id);
        districtRepository.deleteById(id);
    }

    private DistrictDTO convertToDTO(DistrictEntity entity) {
        DistrictDTO dto = conversionService.convert(entity, DistrictDTO.class);
        if (dto == null) {
            throw new BadRequestCustomException("District conversion failed", "district", "conversionfailed");
        }
        return dto;
    }

    private DistrictEntity convertToEntity(DistrictDTO dto) {
        DistrictEntity entity = conversionService.convert(dto, DistrictEntity.class);
        if (entity == null) {
            throw new BadRequestCustomException("District conversion failed", "district", "conversionfailed");
        }
        return entity;
    }
}