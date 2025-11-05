package com.octl2.api.commons.mapper;

import com.octl2.api.dto.ProvinceDTO;
import com.octl2.api.dto.reponse.DistrictResponse;
import com.octl2.api.dto.reponse.LogisticResponse;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

@Component
@AllArgsConstructor
public class LocationMapper {
    public LogisticResponse toResponseDto(Integer id, String name, String shortname, String code, String des) {
        LogisticResponse responseDto = new LogisticResponse();
        responseDto.setLocationId(id);
        responseDto.setLocationName(name);
        return responseDto;
    }

    public ProvinceDTO toProvinceDto(Object[] result) {
        if (result == null || result.length < 5) {
            return null;
        }
        return new ProvinceDTO() {

            public Integer getId() {
                if (result[0] == null) return null;
                if (result[0] instanceof Integer) {
                    return ((Integer) result[0]);
                }
                return (Integer) result[0];
            }

            @Override
            public String getName() {
                return null;
            }

            @Override
            public String getShortname() {
                return result[2] != null ? (String) result[2] : null;
            }

            @Override
            public String getCode() {
                return result[3] != null ? (String) result[3] : null;
            }

            @Override
            public String getDescription() {
                return result[4] != null ? (String) result[4] : null;
            }
        };
    }

    public List<ProvinceDTO> toProvinceList(List<Object[]> listResult) {
        if (CollectionUtils.isEmpty(listResult)) return new ArrayList<>();
        List<ProvinceDTO> dtos = new ArrayList<>();
        for (Object[] result : listResult) {
            ProvinceDTO dto = toProvinceDto(result);
            if (dto != null) {
                dtos.add(dto);
            }
        }
        return dtos;
    }

    public DistrictResponse toDistrictDto(Object[] result) {
        if (result == null || result.length < 5) {
            return null;
        }
        DistrictResponse dto = new DistrictResponse();
        dto.setId(result[0] != null ? (Integer) result[0] : null);
        dto.setName(result[1] != null ? (String) result[1] : null);
        dto.setShortname(result[2] != null ? (String) result[2] : null);
        dto.setCode(result[3] != null ? (String) result[3] : null);
        dto.setDescription(result[4] != null ? (String) result[4] : null);
        return dto;
    }

    public List<DistrictResponse> toDistrictList(List<Object[]> listResult) {
        if (CollectionUtils.isEmpty(listResult)) return new ArrayList<>();
        List<DistrictResponse> dtos = new ArrayList<>();
        for (Object[] result : listResult) {
            DistrictResponse dto = toDistrictDto(result);
            if (dto != null) {
                dtos.add(dto);
            }
        }
        return dtos;
    }
}

