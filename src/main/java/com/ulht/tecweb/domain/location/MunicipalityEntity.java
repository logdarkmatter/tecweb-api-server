package com.ulht.tecweb.domain.location;

import com.ulht.tecweb.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@Entity
@Table(name = "municipality")
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MunicipalityEntity extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "district_id", nullable = false)
    DistrictEntity district;

    @Column(name = "name", nullable = false)
    String name;
}
