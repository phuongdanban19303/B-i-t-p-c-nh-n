package com.octl2.api.repository;

import com.octl2.api.consts.Const;
import com.octl2.api.dto.FfmMappingProjection;
import com.octl2.api.entity.BpPartner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface MappingFMandLMRepository extends JpaRepository<BpPartner, Long> {
    @Query(value = "SELECT DISTINCT ON (f.partner_id, l.partner_id, w.warehouse_id) " +
            " f.partner_id as ffmId, " +
            " f.name as ffmName, " +
            " l.partner_id as lmId, " +
            " l.name as lmName, " +
            " l.shortname as lmShortname, " +
            " l.partner_type as lmType, " +
            " w.warehouse_id as whId, " +
            " w.warehouse_name as whName, " +
            " w.warehouse_shortname as whShortname " +
            "FROM bp_partner f " +
            "LEFT JOIN cf_mapping_ffm_lm m ON f.partner_id = m.ffm_id " +
            "LEFT JOIN bp_partner l ON l.partner_id = m.lm_id " +
            "LEFT JOIN bp_warehouse w ON f.partner_id = w.ffm_id " +
            "WHERE f.partner_type = " + Const.FULFILMENT_TYPE + " " +
            "ORDER BY f.partner_id, l.partner_id, w.warehouse_id",
            nativeQuery = true)
    List<FfmMappingProjection> findAllFfmWithMapping();
}
