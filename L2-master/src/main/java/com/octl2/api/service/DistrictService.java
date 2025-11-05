package com.octl2.api.service;

import com.octl2.api.dto.reponse.LogisticResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DistrictService {
    List<LogisticResponse> getLogisticDistrictByLevel(Integer provinceI);

}
