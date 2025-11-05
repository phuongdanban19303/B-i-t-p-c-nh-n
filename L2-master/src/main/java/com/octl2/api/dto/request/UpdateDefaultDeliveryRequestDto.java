package com.octl2.api.dto.request;


import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

@Data
public class UpdateDefaultDeliveryRequestDto {
    private Integer locationId;
    private Integer ffmId;
    private Integer lmId;
    private Integer whId;

}
