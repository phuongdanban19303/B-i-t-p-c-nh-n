package com.octl2.api.repository;

import com.octl2.api.consts.Const;
import com.octl2.api.dto.WarehouseProjection;
import com.octl2.api.entity.BpWarehouse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WarehouseRepository extends JpaRepository<BpWarehouse, Long> {
    @Query(value = "SELECT DISTINCT " +
            "wh.warehouse_id AS id, " +
            "wh.partner_id AS ffmId, " +
            "wh.warehouse_name AS name, " +
            "wh.warehouse_shortname AS wareShortname " +
            "FROM lc_province p " +
            "LEFT JOIN lc_district dt ON p.prv_id = dt.prv_id " +
            "LEFT JOIN lc_subdistrict sdt ON dt.dt_id = sdt.dt_id " +
            "JOIN cf_default_delivery cdd ON cdd.province_id = " +
            "   CASE :levelMapping " +
            "    WHEN " + Const.LEVEL_PROVINCE + " THEN p.prv_id " +
            "    WHEN " + Const.LEVEL_DISTRICT + " THEN dt.dt_id " +
            "    WHEN " + Const.LEVEL_SUB_DISTRICT + " THEN sdt.sdt_id " +
            "   END " +
            "JOIN bp_warehouse wh ON wh.warehouse_id = cdd.warehouse_id " +
            "WHERE p.prv_id = :provinceId", nativeQuery = true)
    List<Object[]> findWarehouseProvince(
            @Param("provinceId") Integer provinceId,
            @Param("levelMapping") int levelMapping);
    @Query(value =
            "SELECT DISTINCT " +
                    "wh.warehouse_id AS WarehouseId, " +
                    "wh.partner_id AS PartnerId, " +
                    "wh.warehouse_name AS WarehouseName, " +
                    "wh.warehouse_shortname AS WarehouseShortname " +
                    "FROM lc_district dt " +
                    "JOIN lc_province p ON dt.prv_id = p.prv_id " +
                    "LEFT JOIN lc_subdistrict sdt ON dt.dt_id = sdt.dt_id " +
                    "JOIN cf_default_delivery cdd ON cdd.province_id = CASE :levelMapping " +
                    "    WHEN " + Const.LEVEL_PROVINCE + " THEN p.prv_id " +
                    "    WHEN " + Const.LEVEL_DISTRICT + " THEN dt.dt_id " +
                    "    WHEN " + Const.LEVEL_SUB_DISTRICT + " THEN sdt.sdt_id " +
                    "END " +
                    "JOIN bp_warehouse wh ON wh.warehouse_id = cdd.warehouse_id " +
                    "WHERE dt.dt_id = :districtId " +
                    "AND p.prv_id = :provinceId",
            countQuery =
                    "SELECT COUNT(DISTINCT wh.warehouse_id) " +   // ⚠️ sửa lại cho đồng nhất
                            "FROM lc_district dt " +
                            "JOIN lc_province p ON dt.prv_id = p.prv_id " +
                            "LEFT JOIN lc_subdistrict sdt ON dt.dt_id = sdt.dt_id " +
                            "JOIN cf_default_delivery cdd ON cdd.province_id = CASE :levelMapping " +
                            "    WHEN " + Const.LEVEL_PROVINCE + " THEN p.prv_id " +
                            "    WHEN " + Const.LEVEL_DISTRICT + " THEN dt.dt_id " +
                            "    WHEN " + Const.LEVEL_SUB_DISTRICT + " THEN sdt.sdt_id " +
                            "END " +
                            "JOIN bp_warehouse wh ON wh.warehouse_id = cdd.warehouse_id " +
                            "WHERE dt.dt_id = :districtId " +
                            "AND p.prv_id = :provinceId",
            nativeQuery = true)
    Page<WarehouseProjection> findWareHouseDistrict(
            @Param("districtId") Integer districtId,
            @Param("provinceId") Integer provinceId,
            @Param("levelMapping") Integer levelMapping,
            Pageable pageable
    );

    @Query(value =
            "SELECT DISTINCT " +
                    "wh.warehouse_id AS WarehouseId, " +
                    "wh.partner_id AS PartnerId, " +
                    "wh.warehouse_name AS WarehouseName, " +
                    "wh.warehouse_shortname AS WarehouseShortname " +
                    "FROM lc_subdistrict sdt " +
                    "JOIN lc_district dt ON sdt.dt_id = dt.dt_id " +
                    "JOIN lc_province p ON dt.prv_id = p.prv_id " +
                    "JOIN cf_default_delivery cdd ON cdd.province_id = CASE :levelMapping " +
                    "    WHEN " + Const.LEVEL_PROVINCE + " THEN p.prv_id " +
                    "    WHEN " + Const.LEVEL_DISTRICT + " THEN dt.dt_id " +
                    "    WHEN " + Const.LEVEL_SUB_DISTRICT + " THEN sdt.sdt_id " +
                    "END " +
                    "JOIN bp_warehouse wh ON wh.warehouse_id = cdd.warehouse_id " +
                    "WHERE sdt.sdt_id = :subDistrictId " +
                    "AND p.prv_id = :provinceId",
            countQuery =
                    "SELECT COUNT(DISTINCT wh.warehouse_id) " +
                            "FROM lc_subdistrict sdt " +
                            "JOIN lc_district dt ON sdt.dt_id = dt.dt_id " +
                            "JOIN lc_province p ON dt.prv_id = p.prv_id " +
                            "JOIN cf_default_delivery cdd ON cdd.province_id = CASE :levelMapping " +
                            "    WHEN " + Const.LEVEL_PROVINCE + " THEN p.prv_id " +
                            "    WHEN " + Const.LEVEL_DISTRICT + " THEN dt.dt_id " +
                            "    WHEN " + Const.LEVEL_SUB_DISTRICT + " THEN sdt.sdt_id " +
                            "END " +
                            "JOIN bp_warehouse wh ON wh.warehouse_id = cdd.warehouse_id " +
                            "WHERE sdt.sdt_id = :subDistrictId " +
                            "AND p.prv_id = :provinceId",
            nativeQuery = true)
    Page<WarehouseProjection> findWareHouseSubDistrict(
            @Param("subDistrictId") Integer subDistrictId,
            @Param("provinceId") Integer provinceId,
            @Param("levelMapping") Integer levelMapping,
            Pageable pageable
    );

    @Query(value = "select " +
            "wh.warehouse_id as id," +
            "wh.partner_id AS ffmId," +
            "wh.warehouse_name AS name," +
            "wh.warehouse_shortname AS wareShortname  " +
            "from bp_warehouse wh " +
            "join bp_partner ffm on wh.partner_id = ffm.pn_id " +
            "where ffm.pn_type =" + Const.FULFILMENT_TYPE + " and ffm.pn_id = :ffmId ;", nativeQuery = true)
    List<WarehouseProjection> findWareHouseByFfmId(@Param("ffmId") Integer ffmId);
}