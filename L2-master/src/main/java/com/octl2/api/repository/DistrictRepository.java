package com.octl2.api.repository;

import com.octl2.api.entity.LcDistrict;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DistrictRepository extends JpaRepository<LcDistrict, Integer> {

    @Query(
            value = "SELECT dt.dt_id AS id, dt.name, dt.shortname, dt.code, dt.dcsr AS description " +
                    "FROM lc_district dt WHERE dt.prv_id = :provinceId",
            nativeQuery = true
    )
    List<Object[]> findDistrictIdsByProvinceId(@Param("provinceId") Integer provinceId);


    @Query(value = "SELECT * FROM lc_district dt WHERE dt.prv_id = :provinceId", nativeQuery = true)
    List<LcDistrict> findByProvinceId(@Param("provinceId") Integer provinceId);

}

