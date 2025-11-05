package com.octl2.api.service;

import com.octl2.api.dto.reponse.LogisticResponse;
import com.octl2.api.dto.reponse.PageResponse;
import org.springframework.data.domain.Pageable;

import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayInputStream;
import java.util.List;

public interface LogisticService {
    List<LogisticResponse> getLogisticByProvince();
    List<LogisticResponse> getLogisticDistrictByLevel(Integer provinceId, Pageable pageable);
}
