package com.octl2.api.service;


    public interface UpdateDefaultDeliveryService {

        Boolean updateDefaultDeliveryProvince(Integer provinceId, Integer ffmId, Integer lmId, Integer whId);

        Boolean updateDefaultDeliveryDistrict(Integer districtId, Integer ffmId, Integer lmId, Integer whId);

        Boolean updateDefaultDeliverySubdistrict(Integer subDistrictId, Integer ffmId, Integer lmId, Integer whId);
    }


