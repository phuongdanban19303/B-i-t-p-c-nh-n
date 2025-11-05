package com.octl2.api.dto.reponse;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PartnerResponse {
    private Integer partnerId;
    private String name;
    private String shortName;
    private Integer partnerType;
}
