package com.octl2.api.commons.mapper;



import com.octl2.api.dto.FfmMappingProjection;
import com.octl2.api.dto.PartnerProjection;
import com.octl2.api.dto.WarehouseProjection;
import com.octl2.api.dto.reponse.FfmResponeDto;
import com.octl2.api.dto.reponse.PartnerResponse;
import com.octl2.api.dto.reponse.WarehouseResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class FfmMapper {
    public static List<FfmResponeDto> mapToResponses(List<FfmMappingProjection> projections) {

        Map<Long, FfmResponeDto> responseMap = new HashMap<>();

        for (FfmMappingProjection p : projections) {
            if (p.getFfmId() == null) continue;
            FfmResponeDto resp = responseMap.get(p.getFfmId());
            if (resp == null) {
                resp = new FfmResponeDto(p.getFfmId(), p.getFfmName(),
                        new ArrayList<>(), new ArrayList<>());
                responseMap.put(p.getFfmId(), resp);
            }

            if (p.getLmId() != null) {
                boolean exists = resp.getLastMiles().stream()
                        .anyMatch(lm -> lm.getPartnerId().equals(p.getLmId()));
                if (!exists) {
                    resp.getLastMiles().add(new PartnerResponse(p.getLmId(), p.getLmName(), p.getLmShortname(), p.getLmType()));
                }
            }

            // WH
            if (p.getWhId() != null) {
                boolean exists = resp.getWarehouses().stream()
                        .anyMatch(wh -> wh.getWarehouseId().equals(p.getWhId()));
                if (!exists) {
                    resp.getWarehouses().add(new WarehouseResponse(p.getWhId(), p.getWhName(), p.getWhShortname()));
                }
            }
        }

        return new ArrayList<>(responseMap.values());
    }

}