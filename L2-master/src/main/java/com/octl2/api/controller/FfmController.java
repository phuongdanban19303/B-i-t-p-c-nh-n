package com.octl2.api.controller;

import com.octl2.api.commons.OctResponse;
import com.octl2.api.dto.reponse.FfmResponeDto;
import com.octl2.api.service.FfmService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ffm")
public class FfmController {
    @Autowired
    private final FfmService ffmService;
    @GetMapping("/all")
    public OctResponse<List<FfmResponeDto>> getAll() {
        List<FfmResponeDto> ffmList = ffmService.getAllFfmInfo();
        return OctResponse.build(ffmList);
    }
}

