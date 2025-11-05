package com.octl2.api.service.impl;


import com.octl2.api.commons.mapper.LogisticMapper;
import com.octl2.api.dto.LogisticProjection;
import com.octl2.api.dto.reponse.LogisticResponse;


import com.octl2.api.repository.DefaultDeliveryRepositor;
import com.octl2.api.service.ProvinceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@RequiredArgsConstructor
@Slf4j
public class ProvinceServiceImpl implements ProvinceService {
    @Value("${logistics.levelMapping}")
    private Integer levelMapping;
    private final DefaultDeliveryRepositor DefaultDeliveryRepositor;
    @Override
    public List<LogisticResponse> getLogisticProvinceByLevel() {

        List<LogisticProjection> projections = DefaultDeliveryRepositor.findLogisticsProvinceByLevel(levelMapping);
        return LogisticMapper.mapToResponses(projections);
    }};


