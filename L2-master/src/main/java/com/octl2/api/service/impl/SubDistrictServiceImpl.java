package com.octl2.api.service.impl;

import com.octl2.api.commons.mapper.LocationMapper;
import com.octl2.api.commons.validation.CustomValidator;
import com.octl2.api.dto.reponse.DistrictResponse;
import com.octl2.api.dto.reponse.LogisticResponse;
import com.octl2.api.repository.DistrictRepository;
import com.octl2.api.service.SubDistrictService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class SubDistrictServiceImpl implements SubDistrictService {

    private final DistrictRepository districtRepository;
    private final LocationMapper locationMapper;
    private final CustomValidator validator;

    @Override
    public List<LogisticResponse> getLogisticSubDistrictByLevel(Integer provinceId, Integer levelMapping, Pageable pageable) {
        validator.checkValidProvinceId(provinceId);
        validator.checkValidPageable(pageable);

        List<LogisticResponse> result = new ArrayList<>();

        List<DistrictResponse> districts = locationMapper.toDistrictList(districtRepository.findDistrictIdsByProvinceId(provinceId));

        for (DistrictResponse district : districts) {

            LogisticResponse response = locationMapper.toResponseDto(district.getId(), district.getName(), district.getShortname(), district.getCode(), district.getDescription());
            response.setListFFM(new ArrayList<>());
            response.setListLM(new ArrayList<>());
            response.setListWH(new ArrayList<>());
            result.add(response);
        }

        return result;
    }
}


