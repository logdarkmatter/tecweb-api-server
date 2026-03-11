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
public class DistrictDTOToDistrictEntityConverter implements Converter<DistrictDTO, DistrictEntity> {

    @Override
    public DistrictEntity convert(DistrictDTO source) {
        DistrictEntity districtEntity = DistrictEntity.builder()
                .id(source.getId())
                .createdBy(source.getCreatedBy())
                .createdDate(source.getCreatedDate())
                .lastModifiedBy(source.getLastModifiedBy())
                .lastModifiedDate(source.getLastModifiedDate())
                .name(source.getName())
                .build();

        districtEntity.setMunicipalities(convertMunicipalities(source.getMunicipalities(), districtEntity));

        return districtEntity;
    }

    private List<MunicipalityEntity> convertMunicipalities(List<MunicipalityDTO> municipalities, DistrictEntity districtEntity) {
        if (municipalities == null) {
            return List.of();
        }

        return municipalities.stream().map(municipality -> MunicipalityEntity.builder()
                .id(municipality.getId())
                .createdBy(municipality.getCreatedBy())
                .createdDate(municipality.getCreatedDate())
                .lastModifiedBy(municipality.getLastModifiedBy())
                .lastModifiedDate(municipality.getLastModifiedDate())
                .name(municipality.getName())
                .district(districtEntity)
                .build()).collect(Collectors.toList());
    }
}
