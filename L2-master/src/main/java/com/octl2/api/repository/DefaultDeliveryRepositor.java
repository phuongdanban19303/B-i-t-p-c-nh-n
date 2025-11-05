package com.octl2.api.repository;

import com.octl2.api.consts.Const;
import com.octl2.api.dto.DataExport;
import com.octl2.api.dto.LogisticProjection;
import com.octl2.api.dto.PartnerProjection;
import com.octl2.api.entity.CfDefaultDelivery;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DefaultDeliveryRepositor extends JpaRepository<CfDefaultDelivery, Integer> {
//
//    @Query(value =
//            "SELECT DISTINCT " +
//                    "   p.province_id   AS provinceId, " +
//                    "   p.name          AS provinceName, " +
//                    "   CASE :levelMapping " +
//                    "       WHEN 1 THEN p.province_id " +
//                    "       WHEN 2 THEN d.district_id " +
//                    "       WHEN 3 THEN s.subdistrict_id " +
//                    "   END AS locationId, " +
//                    "   CASE :levelMapping " +
//                    "       WHEN 1 THEN p.name " +
//                    "       WHEN 2 THEN d.name " +
//                    "       WHEN 3 THEN s.name " +
//                    "   END AS locationName, " +
//                    "   ffm.partner_id  AS ffmId, " +
//                    "   ffm.name        AS ffmName, " +
//                    "   ffm.shortname   AS ffmShortname, " +
//                    "   lm.partner_id   AS lmId, " +
//                    "   lm.name         AS lmName, " +
//                    "   lm.shortname    AS lmShortname, " +
//                    "   wh.warehouse_id   AS whId, " +
//                    "   wh.warehouse_name AS whName, " +
//                    "   wh.warehouse_shortname AS whShortname " +
//                    "FROM cf_default_delivery cdd " +
//                    // luôn join province để có province info
//                    "LEFT JOIN lc_province p ON p.province_id = " +
//                    "   CASE " +
//                    "       WHEN :levelMapping = 1 THEN cdd.location_id " +
//                    "       WHEN :levelMapping = 2 THEN (SELECT d2.province_id FROM lc_district d2 WHERE d2.district_id = cdd.location_id) " +
//                    "       WHEN :levelMapping = 3 THEN (SELECT d3.province_id " +
//                    "                                   FROM lc_district d3 " +
//                    "                                   JOIN lc_subdistrict s3 ON s3.district_id = d3.district_id " +
//                    "                                   WHERE s3.subdistrict_id = cdd.location_id) " +
//                    "   END " +
//                    "LEFT JOIN lc_district d ON (:levelMapping = 2 AND cdd.location_id = d.district_id) " +
//                    "LEFT JOIN lc_subdistrict s ON (:levelMapping = 3 AND cdd.location_id = s.subdistrict_id) " +
//                    "LEFT JOIN bp_partner ffm ON ffm.partner_id = cdd.ffm_id AND ffm.partner_type = 122 " +
//                    "LEFT JOIN bp_partner lm ON lm.partner_id = cdd.lastmile_id AND lm.partner_type = 121 " +
//                    "LEFT JOIN bp_warehouse wh ON wh.warehouse_id = cdd.warehouse_id",
//            nativeQuery = true)
//    List<LogisticProjection> findLogisticsProvinceByLevel(@Param("levelMapping") int levelMapping);
@Query(value =
        "SELECT DISTINCT " +
                "    p.province_id   AS provinceId, " +
                "    p.name          AS provinceName, " +
                "    CASE :levelMapping " +
                "        WHEN 1 THEN p.province_id " +
                "        WHEN 2 THEN dtr.district_id " +
                "        WHEN 3 THEN ls.subdistrict_id " +
                "    END AS locationId, " +
                "    CASE :levelMapping " +
                "        WHEN 1 THEN p.name " +
                "        WHEN 2 THEN dtr.name " +
                "        WHEN 3 THEN ls.name " +
                "    END AS locationName, " +
                "    ffm.partner_id   AS ffmId, " +
                "    ffm.name         AS ffmName, " +
                "    ffm.shortname    AS ffmShortname, " +
                "    lm.partner_id    AS lmId, " +
                "    lm.name          AS lmName, " +
                "    lm.shortname     AS lmShortname, " +
                "    wh.warehouse_id  AS whId, " +
                "    wh.warehouse_name    AS whName, " +
                "    wh.warehouse_shortname AS whShortname " +
                "FROM lc_province p " +
                "LEFT JOIN lc_district dtr ON dtr.province_id = p.province_id " +
                "LEFT JOIN lc_subdistrict ls ON ls.district_id = dtr.district_id " +
                "LEFT JOIN cf_default_delivery cfd ON cfd.location_id = " +
                "   CASE " +
                "       WHEN :levelMapping = 1 THEN p.province_id " +
                "       WHEN :levelMapping = 2 THEN dtr.district_id " +
                "       WHEN :levelMapping = 3 THEN ls.subdistrict_id " +
                "   END " +
                "LEFT JOIN bp_partner ffm ON ffm.partner_id = cfd.ffm_id AND ffm.partner_type = 122 " +
                "LEFT JOIN bp_partner lm  ON lm.partner_id  = cfd.lastmile_id AND lm.partner_type = 121 " +
                "LEFT JOIN bp_warehouse wh ON wh.warehouse_id = cfd.warehouse_id ",
        nativeQuery = true)
List<LogisticProjection> findLogisticsProvinceByLevel(@Param("levelMapping") int levelMapping);

    @Query(value =
            "SELECT DISTINCT " +
                    "   p.province_id   AS provinceId, " +
                    "   p.name          AS provinceName, " +
                    "   CASE :levelMapping " +
                    "       WHEN 1 THEN p.province_id " +
                    "       WHEN 2 THEN dtr.district_id " +
                    "       WHEN 3 THEN ls.subdistrict_id " +
                    "   END AS locationId, " +
                    "   CASE :levelMapping " +
                    "       WHEN 1 THEN p.name " +
                    "       WHEN 2 THEN dtr.name " +
                    "       WHEN 3 THEN ls.name " +
                    "   END AS locationName, " +
                    "   ffm.partner_id   AS ffmId, " +
                    "   ffm.name         AS ffmName, " +
                    "   ffm.shortname    AS ffmShortname, " +
                    "   lm.partner_id    AS lmId, " +
                    "   lm.name          AS lmName, " +
                    "   lm.shortname     AS lmShortname, " +
                    "   wh.warehouse_id  AS whId, " +
                    "   wh.warehouse_name    AS whName, " +
                    "   wh.warehouse_shortname AS whShortname " +
                    "FROM lc_province p " +
                    "LEFT JOIN lc_district dtr ON dtr.province_id = p.province_id " +
                    "LEFT JOIN lc_subdistrict ls ON ls.district_id = dtr.district_id " +
                    "LEFT JOIN cf_default_delivery cfd ON cfd.location_id = " +
                    "   CASE " +
                    "       WHEN :levelMapping = 1 THEN p.province_id " +
                    "       WHEN :levelMapping = 2 THEN dtr.district_id " +
                    "       WHEN :levelMapping = 3 THEN ls.subdistrict_id " +
                    "       ELSE NULL " +
                    "   END " +
                    "LEFT JOIN bp_partner ffm ON ffm.partner_id = cfd.ffm_id AND ffm.partner_type = 122 " +
                    "LEFT JOIN bp_partner lm  ON lm.partner_id  = cfd.lastmile_id AND lm.partner_type = 121 " +
                    "LEFT JOIN bp_warehouse wh ON wh.warehouse_id = cfd.warehouse_id " +
                    "WHERE p.province_id = :provinceId",
            nativeQuery = true)
    List<LogisticProjection> findLogisticsByProvinceAndLevel(
            @Param("provinceId") Integer provinceId,
            @Param("levelMapping") Integer levelMapping
    );




//    @Query(value =
//            "select p.prv_id as provinceId," +
//                    "       p.name as provinceName, " +
//                    "       ffm.pn_id as fulfilmentId," +
//                    "       ffm.name as fulfilmentName, " +
//                    "       lm.pn_id as lastMileId," +
//                    "       lm.name as lastMileName, " +
//                    "       wh.warehouse_id as wareHouseId," +
//                    "       wh.warehouse_name as wareHouseName " +
//                    "from cf_default_delivery cdd  join lc_province p  on cdd.province_id = p.prv_id " +
//                    "                              join bp_partner ffm on cdd.partner_id = ffm.pn_id and ffm.pn_type = " + Const.FULFILMENT_TYPE +
//                    "                              join bp_partner lm on cdd.lastmile_id = lm.pn_id and lm.pn_type = " + Const.LAST_MILE_TYPE +
//                    "                              join bp_warehouse wh on cdd.warehouse_id = wh.warehouse_id " +
//                    "order by p.prv_id", nativeQuery = true)
//    List<DataExport> dataProvinceLogisticExport();
//
//    @Query(value = "select p.prv_id as provinceId,p.name as provinceName," +
//            "       d.dt_id as districtId,d.name as districtName," +
//            "       ffm.pn_id as fulfilmentId,ffm.name as fulfilmentName," +
//            "       lm.pn_id as lastMileId,lm.name as lastMileName," +
//            "       wh.warehouse_id as wareHouseId,wh.warehouse_name as wareHouseName " +
//            "from cf_default_delivery cdd join lc_district d on cdd.province_id = d.dt_id" +
//            "                             join lc_province p on d.prv_id = p.prv_id" +
//            "                             join bp_partner ffm on cdd.partner_id = ffm.pn_id and ffm.pn_type =" + Const.FULFILMENT_TYPE +
//            "                             join bp_partner lm on cdd.lastmile_id = lm.pn_id and lm.pn_type =" + Const.LAST_MILE_TYPE +
//            "                             join bp_warehouse wh on cdd.warehouse_id = wh.warehouse_id " +
//            "order by p.prv_id", nativeQuery = true)
//    List<DataExport> dataDistrictLogisticExport();
//
//    @Query(value = "select p.prv_id as provinceId,p.name as provinceName," +
//            "       d.dt_id as districtId,d.name as districtName," +
//            "       sdt.sdt_id as subDistrictId,sdt.name as subDistrictName," +
//            "       ffm.pn_id as fulfilmentId,ffm.name as fulfilmentName," +
//            "       lm.pn_id as lastMileId,lm.name as lastMileName," +
//            "       wh.warehouse_id as wareHouseId,wh.warehouse_name as wareHouseName " +
//            "from cf_default_delivery cdd join lc_subdistrict sdt on cdd.province_id = sdt.sdt_id" +
//            "                             join lc_district d on sdt.dt_id = d.dt_id" +
//            "                             join lc_province p on d.prv_id = p.prv_id" +
//            "                             join bp_partner ffm on cdd.partner_id = ffm.pn_id and ffm.pn_type =" + Const.FULFILMENT_TYPE +
//            "                             join bp_partner lm on cdd.lastmile_id = lm.pn_id and lm.pn_type =" + Const.LAST_MILE_TYPE +
//            "                             join bp_warehouse wh on cdd.warehouse_id = wh.warehouse_id " +
//            "order by p.prv_id", nativeQuery = true)
//    List<DataExport> dataSubDistrictLogisticExport();

    @Query(value = "SELECT * FROM cf_default_delivery   WHERE  location_id= :locationId limit 1", nativeQuery = true)
    List<CfDefaultDelivery> findByLocationId(@Param("locationId") Integer locationId);

}
