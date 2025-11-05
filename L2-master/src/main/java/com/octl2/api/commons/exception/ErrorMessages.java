package com.octl2.api.commons.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorMessages implements ErrorMessage {
    SUCCESS(200, "Success"),

    BAD_REQUEST(400, "Bad request"),
    UNSUPPORTED_TYPE(405, "Unsupported response type"),
    INVALID_VALUE(400_001, "Invalid value"),
    INVALID_VALUE_LEVEL_MAPPING(406, "Invalid levelMapping. Allowed values: 1, 2, 3"),
    SAVE_DATABASE_ERROR(400_002, "Save database error"),
    MISSING_REQUIRED_FIELD(400_003, "Missing required field"),
    NOT_FOUND(404, "Resource not found"),
    INVALID_PAGE_NUMBER(407, "Page number exceeds the available pages"),
    INVALID_LOCATION_LEVEL_PROVINCE(408, "No update performed: mapping level is set to Province!"),
    INVALID_LOCATION_LEVEL_DISTRICT(409, "No update performed: mapping level is set to District!"),
    INVALID_PATH_VARIABLE(410,"Invalid Path Variable"),
    PROVINCE_NOT_FOUND(404_001, "Province not found"),
    DISTRICT_NOT_FOUND(404_002, "District not found"),
    SUBDISTRICT_NOT_FOUND(404_003, "SubDistrict not found"),
    INVALID_PAGE_PARAMETERS(400_004, "Invalid page parameters"),
    INVALID_PROVINCE_ID(400_005, "Invalid province ID");

    private final int code;
    private final String message;
}
