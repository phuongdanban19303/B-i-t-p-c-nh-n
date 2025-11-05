package com.octl2.api.dto.reponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.List;
@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class FfmResponeDto {
    private Long ffmId;
    private String ffmName;
    private List<PartnerResponse> lastMiles;
    private List<WarehouseResponse> warehouses;
}
