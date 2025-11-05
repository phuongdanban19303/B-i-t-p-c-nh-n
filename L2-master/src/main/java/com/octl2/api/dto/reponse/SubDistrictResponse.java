package com.octl2.api.dto.reponse;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class SubDistrictResponse {
    private Integer id;
    private String name;
    private String code;
}
