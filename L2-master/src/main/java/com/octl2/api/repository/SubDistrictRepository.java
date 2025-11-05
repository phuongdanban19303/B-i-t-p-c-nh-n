package com.octl2.api.repository;

import com.octl2.api.entity.LcSubdistrict;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubDistrictRepository extends JpaRepository<LcSubdistrict, Integer> {

    @Query(
            value = "SELECT sdt.sdt_id AS id, sdt.name, NULL as shortname, sdt.code, NULL as description " +
                    "FROM lc_subdistrict sdt " +
                    "JOIN lc_district dt ON sdt.dt_id = dt.dt_id " +
                    "WHERE dt.prv_id = :provinceId",
            nativeQuery = true
    )
    List<Object[]> findSubDistrictIdsByProvinceId(@Param("provinceId") Integer provinceId);

    @Query(value = "SELECT * FROM lc_subdistrict sdt WHERE sdt.dt_id = :districtId", nativeQuery = true)
    List<LcSubdistrict> findByDistrictId(@Param("districtId") Integer districtId);
}