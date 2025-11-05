package com.octl2.api.commons.mapper;

import com.octl2.api.dto.LogisticProjection;
import com.octl2.api.dto.reponse.LogisticResponse;
import com.octl2.api.dto.reponse.PartnerResponse;
import com.octl2.api.dto.reponse.WarehouseResponse;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
public class LogisticMapper {
    public static List<LogisticResponse> mapToResponses(List<LogisticProjection> projections) {
        Map<Integer, LogisticResponse> responseMap = new HashMap<>();

        for (LogisticProjection p : projections) {
            log.info(projections.size() + "");
            if (p.getLocationId() == null) {
                continue;
            }

            LogisticResponse resp = responseMap.get(p.getLocationId());
            if (resp == null) {
                resp = new LogisticResponse(p.getProvinceId(), p.getProvinceName(), p.getLocationId(), p.getLocationName(),
                        new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
                responseMap.put(p.getLocationId(), resp);
            }

            if (p.getFfmId() != null) {
                resp.getListFFM().add(new PartnerResponse(p.getFfmId(), p.getFfmName(), p.getFfmShortname(), 122));
            }
            if (p.getLmId() != null) {
                resp.getListLM().add(new PartnerResponse(p.getLmId(), p.getLmName(), p.getLmShortname(), 121));
            }
            if (p.getWhId() != null) {
                resp.getListWH().add(new WarehouseResponse(p.getWhId(), p.getWhName(), p.getWhShortname()));
            }
        }

        return new ArrayList<>(responseMap.values());
    }
}
