package com.octl2.api.service.impl;
import com.octl2.api.commons.mapper.LogisticMapper;
import com.octl2.api.dto.LogisticProjection;
import com.octl2.api.dto.reponse.LogisticResponse;
import com.octl2.api.repository.DefaultDeliveryRepositor;
import com.octl2.api.service.DistrictService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.List;

@RequiredArgsConstructor
@Service
public class DistrictServiceImpl implements DistrictService {
    @Value("${logistics.levelMapping}")
    private Integer levelMapping;
    private final DefaultDeliveryRepositor DefaultDeliveryRepositor;
    public List<LogisticResponse> getLogisticDistrictByLevel(Integer provinceId){
        List<LogisticProjection> projections = DefaultDeliveryRepositor.findLogisticsByProvinceAndLevel(provinceId,levelMapping);
        return LogisticMapper.mapToResponses(projections);
    };
}
