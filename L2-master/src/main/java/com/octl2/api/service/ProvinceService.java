package com.octl2.api.service;

import com.octl2.api.dto.ProvinceDTO;
import com.octl2.api.dto.reponse.LogisticResponse;

import java.util.List;

public interface ProvinceService {
    List<LogisticResponse> getLogisticProvinceByLevel();
}
