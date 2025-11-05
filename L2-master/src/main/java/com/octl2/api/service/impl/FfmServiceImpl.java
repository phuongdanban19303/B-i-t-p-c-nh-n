package com.octl2.api.service.impl;

import com.octl2.api.commons.mapper.FfmMapper;
import com.octl2.api.dto.FfmMappingProjection;
import com.octl2.api.dto.PartnerProjection;
import com.octl2.api.dto.reponse.FfmResponeDto;
import com.octl2.api.dto.reponse.PartnerResponse;
import com.octl2.api.dto.reponse.WarehouseResponse;
import com.octl2.api.repository.MappingFMandLMRepository;
import com.octl2.api.repository.PartnerRepository;
import com.octl2.api.repository.WarehouseRepository;
import com.octl2.api.service.FfmService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FfmServiceImpl implements FfmService {
    private final PartnerRepository partnerRepo;
    private final WarehouseRepository wareHouseRepo;
    private final MappingFMandLMRepository mapFfmLmRepo;
    private final MappingFMandLMRepository mappingFMandLMRepo;


    @Override
    public List<FfmResponeDto> getAllFfmInfo() {
        List<FfmMappingProjection> rows = mappingFMandLMRepo.findAllFfmWithMapping();
        return FfmMapper.mapToResponses(rows);
    }};
