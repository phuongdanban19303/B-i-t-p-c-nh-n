package com.octl2.api.controller;


import com.octl2.api.commons.OctResponse;
import com.octl2.api.dto.reponse.LogisticResponse;
import com.octl2.api.dto.request.UpdateDefaultDeliveryRequestDto;
import com.octl2.api.service.*;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.http.fileupload.IOUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/logistics")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Validated
@Slf4j
public class
LogisticController {
    SubDistrictService subDistrictService;
    DistrictService districtService;
    ProvinceService ProvinceService;
    ExportData exportData;
    UpdateDefaultDeliveryService defaultDeliveryService;


    @GetMapping("/provinces")
    public OctResponse<List<LogisticResponse>> getLogisticsByProvince() {
        List<LogisticResponse> response = ProvinceService.getLogisticProvinceByLevel();
        return OctResponse.build(response);
    }
    @GetMapping("/district")
    public OctResponse<List<LogisticResponse>> getLogisticByDistrict(
            @RequestParam(name = "provinceId") Integer provinceId
    ) {
        List<LogisticResponse> response = districtService.getLogisticDistrictByLevel(provinceId);
        return OctResponse.build(response);
    }

    @GetMapping("/subdistricts")
    public OctResponse<List<LogisticResponse>> getLogisticsBySubDistrict(
            @RequestParam Integer provinceId,
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        List<LogisticResponse> response = subDistrictService.getLogisticSubDistrictByLevel(provinceId, 3, pageable);
        return OctResponse.build(response);
    }

    @GetMapping("/export")
    public void exportToExcel(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=LogisticExportData.xlsx");
        ByteArrayInputStream stream = (exportData.exportToExcel());
        IOUtils.copy(stream, response.getOutputStream());
        response.flushBuffer();
    }

    @PutMapping("/province")
    public OctResponse<Boolean> updateProvince(@RequestBody UpdateDefaultDeliveryRequestDto request) {
        Boolean result = defaultDeliveryService.updateDefaultDeliveryProvince(
                request.getLocationId(),
                request.getFfmId(),
                request.getLmId(),
                request.getWhId()
        );
        return OctResponse.build(result);
    }

    @PutMapping("/district")
    public OctResponse<Boolean> updateDistrict(@RequestBody UpdateDefaultDeliveryRequestDto request) {
        Boolean result = defaultDeliveryService.updateDefaultDeliveryDistrict(
                request.getLocationId(),
                request.getFfmId(),
                request.getLmId(),
                request.getWhId()
        );
        return OctResponse.build(result);
    }

    @PutMapping("/subdistrict")
    public OctResponse<Boolean> updateSubdistrict(@RequestBody UpdateDefaultDeliveryRequestDto request) {
        Boolean result = defaultDeliveryService.updateDefaultDeliverySubdistrict(
                request.getLocationId(),
                request.getFfmId(),
                request.getLmId(),
                request.getWhId()
        );
        return OctResponse.build(result);
    }

}