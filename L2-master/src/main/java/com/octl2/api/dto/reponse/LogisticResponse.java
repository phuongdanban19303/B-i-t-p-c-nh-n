package com.octl2.api.dto.reponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LogisticResponse {
    private Integer ProvinceId;
    private String ProvinceName;
    private Integer locationId;
    private String locationName;
    private List<PartnerResponse> listFFM;
    private List<PartnerResponse> listLM;
    private List<WarehouseResponse> listWH;
}
