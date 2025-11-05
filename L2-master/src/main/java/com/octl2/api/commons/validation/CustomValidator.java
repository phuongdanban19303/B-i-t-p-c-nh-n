package com.octl2.api.commons.validation;

import com.octl2.api.commons.exception.ErrorMessages;
import com.octl2.api.commons.exception.OctEntityNotFoundException;
import com.octl2.api.commons.exception.OctException;
import com.octl2.api.commons.exception.OctInvalidInputException;
import com.octl2.api.commons.suberror.ApiMessageError;
import com.octl2.api.commons.suberror.ApiValidatorError;
import com.octl2.api.consts.Const;
import com.octl2.api.dto.request.UpdateDefaultDeliveryRequestDto;
import com.octl2.api.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomValidator {
    private final ProvinceRepository provinceRepo;
    private final DistrictRepository districtRepo;
    private final SubDistrictRepository subDistrictRepo;



    public void checkValidLevelMapping(int levelMapping) {
        if (levelMapping < Const.LEVEL_PROVINCE || levelMapping > Const.LEVEL_SUB_DISTRICT) {
            throw new OctException(ErrorMessages.INVALID_VALUE_LEVEL_MAPPING);
        }
    }

    public void checkValidProvinceId(Integer provinceId) {
        if (provinceId == null || provinceId <= 0) {
            throw new OctInvalidInputException(ErrorMessages.INVALID_PROVINCE_ID, 
                new ApiValidatorError("provinceId", provinceId, "Province ID must be a positive integer"));
        }
        if (!provinceRepo.existsById(provinceId)) {
            throw new OctEntityNotFoundException(ErrorMessages.PROVINCE_NOT_FOUND, 
                new ApiMessageError("Province ID " + provinceId + " does not exist"));
        }
    }

    public void checkValidDistrictId(Integer districtId) {
        if (districtId == null || districtId <= 0) {
            throw new OctInvalidInputException(ErrorMessages.INVALID_VALUE, 
                new ApiValidatorError("districtId", districtId, "District ID must be a positive integer"));
        }
        if (!districtRepo.existsById(districtId)) {
            throw new OctEntityNotFoundException(ErrorMessages.DISTRICT_NOT_FOUND, 
                new ApiMessageError("District ID " + districtId + " does not exist"));
        }
    }

    public void checkValidPageable(Pageable pageable) {
        if (pageable.getPageNumber() < 0) {
            throw new OctInvalidInputException(ErrorMessages.INVALID_PAGE_PARAMETERS, 
                new ApiValidatorError("page", pageable.getPageNumber(), "Page number must be greater than or equal to 0"));
        }
        
        if (pageable.getPageSize() <= 0) {
            throw new OctInvalidInputException(ErrorMessages.INVALID_PAGE_PARAMETERS, 
                new ApiValidatorError("size", pageable.getPageSize(), "Page size must be greater than 0"));
        }
        
        if (pageable.getPageSize() > 100) {
            throw new OctInvalidInputException(ErrorMessages.INVALID_PAGE_PARAMETERS, 
                new ApiValidatorError("size", pageable.getPageSize(), "Page size must be less than or equal to 100"));
        }
    }
}
