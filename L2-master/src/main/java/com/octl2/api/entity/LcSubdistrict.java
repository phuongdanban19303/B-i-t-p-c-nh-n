package com.octl2.api.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

@Getter
@Setter
@Entity
@Table(name = "lc_subdistrict")
public class LcSubdistrict {
    @Id
    @Column(name = "subdistrict_id", nullable = false)
    private Integer id;

    @Column(name = "district_id")
    private Integer districtId;

    @Size(max = 100)
    @Column(name = "name", length = 100)
    private String name;

    @Size(max = 100)
    @Column(name = "shortname", length = 100)
    private String shortname;

    @Size(max = 50)
    @Column(name = "code", length = 50)
    private String code;

    @Size(max = 200)
    @Column(name = "dcsr", length = 200)
    private String dcsr;

}