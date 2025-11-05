package com.octl2.api.commons.mapper;

import com.octl2.api.dto.WarehouseProjection;
import com.octl2.api.dto.reponse.WarehouseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class WareHouseMapper {

    public WarehouseResponse toResponseDto(Object[] result) {
        if (result == null || result.length < 4) {
            return null;
        }

        WarehouseResponse responseDto = new WarehouseResponse();
        responseDto.setWarehouseId(result[0] != null ? (Integer) result[0] : null);
        responseDto.setName(result[2] != null ? (String) result[2] : null);
        responseDto.setShortName(result[3] != null ? (String) result[3] : null);
        return responseDto;
    }

    public List<WarehouseResponse> toListResponse(List<Object[]> wareHouses) {
        if (CollectionUtils.isEmpty(wareHouses)) return new ArrayList<>();
        List<WarehouseResponse> responseDtos = new ArrayList<>();
        for (Object[] result : wareHouses) {
            WarehouseResponse dto = toResponseDto(result);
            if (dto != null) {
                responseDtos.add(dto);
            }
        }
        return responseDtos;
    }
    public WarehouseResponse toResponseDto(WarehouseProjection p) {
        return new WarehouseResponse(
                p.getwarehouse_id(),
                p.getWarehouseName(),
                p.getWareShortname()

        );
    }
}
