package com.octl2.api.repository;

import com.octl2.api.consts.Const;
import com.octl2.api.dto.PartnerProjection;
import com.octl2.api.entity.BpPartner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PartnerRepository extends JpaRepository<BpPartner, Integer> {
    @Query(value = "SELECT partner_id as id,pn_type as partnerType, name,shortname " +
            "FROM bp_partner WHERE pn_type = " + Const.FULFILMENT_TYPE + " "  , nativeQuery = true)
    List<PartnerProjection> findAllFfm();
}
