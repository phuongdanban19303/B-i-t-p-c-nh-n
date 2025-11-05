package com.octl2.api.dto.reponse;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class DistrictResponse {
    private Integer id;
    private String name;
    private String code;
    private String shortname;
    private String description;
    private List<SubDistrictResponse> subDistricts;
}
