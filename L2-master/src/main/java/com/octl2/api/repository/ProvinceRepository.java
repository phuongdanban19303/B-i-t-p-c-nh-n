package com.octl2.api.repository;

import com.octl2.api.dto.ProvinceDTO;
import com.octl2.api.entity.LcProvince;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface ProvinceRepository extends JpaRepository<LcProvince, Integer> {

    @Query(value = "SELECT " +
            " p.prv_id AS id, " +
            " p.name," +
            " p.shortname," +
            " p.code," +
            " p.dcsr AS description " +
            " FROM lc_province AS p", nativeQuery = true)
    List<ProvinceDTO> findAllProvinces();


    boolean existsById(Integer id);
}