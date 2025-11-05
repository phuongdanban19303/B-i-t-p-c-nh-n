package com.octl2.api.service.impl;

import com.octl2.api.entity.CfDefaultDelivery;
import com.octl2.api.entity.LcDistrict;
import com.octl2.api.entity.LcSubdistrict;
import com.octl2.api.repository.DefaultDeliveryRepositor;
import com.octl2.api.repository.DistrictRepository;
import com.octl2.api.repository.ProvinceRepository;
import com.octl2.api.repository.SubDistrictRepository;
import com.octl2.api.service.UpdateDefaultDeliveryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UpdateDefaultDeliveryServiceImpl implements UpdateDefaultDeliveryService {
    @Value("${logistics.levelMapping}")
    private Integer mappingLevel;
    private final DistrictRepository districtRepository;
    private final SubDistrictRepository subDistrictRepository;
    private final DefaultDeliveryRepositor defaultDeliveryRepositor;

    @Transactional
    @Override
    public Boolean updateDefaultDeliveryProvince(Integer provinceId, Integer ffmId, Integer lmId, Integer whId) {
        switch (mappingLevel) {
            case 1:
                updateDefaultDelivery(provinceId, ffmId, lmId, whId);
                break;

            case 2:
                updateDistrictofProvince(provinceId, ffmId, lmId, whId);
                districtRepository.findByProvinceId(provinceId)
                        .forEach(d -> updateSubdistrictofDistrict(d.getId(), ffmId, lmId, whId));
                break;

            case 3:
                updateDistrictofProvince(provinceId, ffmId, lmId, whId);
                districtRepository.findByProvinceId(provinceId)
                        .forEach(d -> updateSubdistrictofDistrict(d.getId(), ffmId, lmId, whId));
                break;

            default:
                throw new IllegalStateException("Invalid mappingLevel: " + mappingLevel);
        }
        return true;
    }

    @Transactional
    @Override
    public Boolean updateDefaultDeliveryDistrict(Integer districtId, Integer ffmId, Integer lmId, Integer whId) {
        switch (mappingLevel) {
            case 1:
                throw new IllegalArgumentException("Không được phép: mapping cấp 1 chỉ cho tỉnh");

            case 2:
                updateDefaultDelivery(districtId, ffmId, lmId, whId);
                break;

            case 3:
                updateSubdistrictofDistrict(districtId, ffmId, lmId, whId);
                break;

            default:
                throw new IllegalStateException("Invalid mappingLevel: " + mappingLevel);
        }
        return true;
    }

    @Transactional
    @Override
    public Boolean updateDefaultDeliverySubdistrict(Integer subDistrictId, Integer ffmId, Integer lmId, Integer whId) {
        switch (mappingLevel) {
            case 1:
                throw new IllegalArgumentException("Không được phép: mapping cấp nhỏ hơn subdistrict");
            case 2:
                throw new IllegalArgumentException("Không được phép: mapping cấp nhỏ hơn subdistrict");

            case 3:
                updateDefaultDelivery(subDistrictId, ffmId, lmId, whId);
                break;

            default:
                throw new IllegalStateException("Invalid mappingLevel: " + mappingLevel);
        }
        return true;
    }

    private void updateDefaultDelivery(Integer locationId, Integer ffmId, Integer lmId, Integer whId) {
        CfDefaultDelivery entity = defaultDeliveryRepositor.findByLocationId(locationId)
                .stream()
                .findFirst()
                .orElse(null);

        if (entity == null) {
            log.warn("Không tìm thấy CfDefaultDelivery cho locationId: {}, bỏ qua update", locationId);
            return;
        }

        entity.setFfmId(ffmId);
        entity.setLastmileId(lmId);
        entity.setWarehouseId(whId);
        defaultDeliveryRepositor.save(entity);

        log.info("Cập nhật CfDefaultDelivery thành công cho locationId: {}", locationId);
    }

    private void updateDistrictofProvince(Integer provinceId, Integer ffmId, Integer lmId, Integer whId) {
        for (LcDistrict district : districtRepository.findByProvinceId(provinceId)) {
            updateDefaultDelivery(district.getId(), ffmId, lmId, whId);
        }
    }

    private void updateSubdistrictofDistrict(Integer districtId, Integer ffmId, Integer lmId, Integer whId) {
        for (LcSubdistrict sub : subDistrictRepository.findByDistrictId(districtId)) {
            updateDefaultDelivery(sub.getId(), ffmId, lmId, whId);
        }
    }
}
