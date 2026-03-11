package com.ulht.tecweb.converter.location;

import com.ulht.tecweb.domain.location.DistrictEntity;
import com.ulht.tecweb.domain.location.MunicipalityEntity;
import com.ulht.tecweb.dto.location.DistrictDTO;
import com.ulht.tecweb.dto.location.MunicipalityDTO;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DistrictEntityToDistrictDTOConverter implements Converter<DistrictEntity, DistrictDTO> {

    @Override
    public DistrictDTO convert(DistrictEntity source) {
        return DistrictDTO.builder()
                .id(source.getId())
                .createdBy(source.getCreatedBy())
                .createdDate(source.getCreatedDate())
                .lastModifiedBy(source.getLastModifiedBy())
                .lastModifiedDate(source.getLastModifiedDate())
                .name(source.getName())
                .municipalities(convertMunicipalities(source.getMunicipalities(), source.getId()))
                .build();
    }

    private List<MunicipalityDTO> convertMunicipalities(List<MunicipalityEntity> municipalities, Long districtId) {
        if (municipalities == null) {
            return List.of();
        }

        return municipalities.stream().map(municipality -> MunicipalityDTO.builder()
                .id(municipality.getId())
                .createdBy(municipality.getCreatedBy())
                .createdDate(municipality.getCreatedDate())
                .lastModifiedBy(municipality.getLastModifiedBy())
                .lastModifiedDate(municipality.getLastModifiedDate())
                .districtId(districtId)
                .name(municipality.getName())
                .build()).collect(Collectors.toList());
    }
}
