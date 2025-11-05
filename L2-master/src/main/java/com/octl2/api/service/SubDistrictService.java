package com.octl2.api.service;

import com.octl2.api.dto.reponse.LogisticResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface SubDistrictService {
    List<LogisticResponse> getLogisticSubDistrictByLevel(Integer provinceId, Integer levelMapping, Pageable pageable);
}





