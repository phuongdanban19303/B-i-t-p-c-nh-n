package com.octl2.api.consts;

import lombok.Getter;

@Getter
public class LogisticConst {

    public static final String UPDATE_LOGISTIC_PROVINCE_SUCCESS = "Update logistic successfully by province!";
    public static final String UPDATE_LOGISTIC_DISTRICT_SUCCESS = "Update logistic successfully by district!";
    public static final String UPDATE_LOGISTIC_SUB_DISTRICT_SUCCESS = "Update logistic successfully by SubDistrict!";
    public static final String LOGISTIC_PROVINCE_SUCCESS = "Get provinces and logistics successfully!";
    public static final String LOGISTIC_DISTRICT_SUCCESS = "Get districts and logistics successfully!";
    public static final String LOGISTIC_SUBDISTRICT_SUCCESS = "Get SubDistricts and logistics successfully!";
    public static final String LOGISTIC_FULFILMENT_SUCCESS = "Get List Fulfilment successfully!";
    public static final String LOGISTIC_LEVEL_MAPPING = "Invalid Level Mapping,Level mapping must be between 1 and 3!";
    public static final String PROVINCE_NOT_FOUND = "No logistic data found for this province";
    public static final String PROVINCE_ID_INVALID = "Invalid Province ID. Please enter a positive number.";
    public static final String PROVINCE_ID_NOT_NULL = "Province ID cannot be null. Please enter a valid province ID.";
    public static final String DISTRICT_ID_NOT_NULL = "District ID cannot be null. Please enter a valid district ID.";
    public static final String SUB_DISTRICT_ID_NOT_NULL = "SubDistrict ID cannot be null. Please enter a valid SubDistrict ID.";
    public static final String DISTRICT_NOT_FOUND = "No logistic data found for this district";
    public static final String SUB_DISTRICT_NOT_FOUND = "No logistic data found for this subDistrict";
    public static final String PROVINCE_NAME_NOT_NULL = "Province name is required";
    public static final String LOGISTICS_NOT_FOUND = "No logistics data found for this area";
    public static final String LEVEL_MAPPING_NOT_NULL = "No logistic data level mapping not null";
    public static final String LOGISTICS_ID_INVALID = "ID cannot be null. Please enter a valid ID.";
    public static final String WAREHOUSE_NOT_FOUND = "Warehouse not found.Please verify and try again";
    public static final String FULFILLMENT_NOT_FOUND = "The fulfillment center could not be found. Please check your input and try again.";
    public static final String LASTMILE_NOT_FOUND = "No last-mile delivery service available";
    public static final String LOCATION_PROVINCE_NOT_FOUND = "Province not found. Please verify the province ID and try again";
    public static final String LOCATION_DISTRICT_NOT_FOUND = "District not found. Please verify the district ID and try again";
    public static final String LOCATION_SUB_DISTRICT_NOT_FOUND = "SubDistrict not found. Please verify the subDistrict ID and try again";


}