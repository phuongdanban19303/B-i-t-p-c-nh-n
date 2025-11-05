package com.octl2.api.entity;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Type;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "bp_warehouse")
public class BpWarehouse {
    @Column(name = "org_id")
    private Integer orgId;

    @Column(name = "ffm_id")
    private Integer ffmId;
    @Id
    @NotNull
    @Column(name = "warehouse_id", nullable = false)
    private Integer warehouseId;

    @Column(name = "warehouse_name")
    @Type(type = "org.hibernate.type.TextType")
    private String warehouseName;

    @Column(name = "warehouse_shortname")
    @Type(type = "org.hibernate.type.TextType")
    private String warehouseShortname;

    @Column(name = "contact_name")
    @Type(type = "org.hibernate.type.TextType")
    private String contactName;

    @Column(name = "contact_phone")
    @Type(type = "org.hibernate.type.TextType")
    private String contactPhone;

    @Column(name = "address")
    @Type(type = "org.hibernate.type.TextType")
    private String address;

    @Column(name = "full_address")
    @Type(type = "org.hibernate.type.TextType")
    private String fullAddress;

    @Column(name = "wards_id")
    private Integer wardsId;

    @Column(name = "wards_code")
    @Type(type = "org.hibernate.type.TextType")
    private String wardsCode;

    @Column(name = "wards_name")
    @Type(type = "org.hibernate.type.TextType")
    private String wardsName;

    @Column(name = "district_id")
    private Integer districtId;

    @Column(name = "district_code")
    @Type(type = "org.hibernate.type.TextType")
    private String districtCode;

    @Column(name = "district_name")
    @Type(type = "org.hibernate.type.TextType")
    private String districtName;

    @Column(name = "province_id")
    private Integer provinceId;

    @Column(name = "province_code")
    @Type(type = "org.hibernate.type.TextType")
    private String provinceCode;

    @Column(name = "province_name")
    @Type(type = "org.hibernate.type.TextType")
    private String provinceName;

    @Column(name = "email")
    @Type(type = "org.hibernate.type.TextType")
    private String email;

    @Column(name = "is_edit_wh")
    private Integer isEditWh;

    @Column(name = "ismain")
    private Integer ismain;

    @Column(name = "latitude")
    private BigDecimal latitude;

    @Column(name = "longitude")
    private BigDecimal longitude;

    @Column(name = "is_active")
    private Integer isActive;

    @Column(name = "createby")
    private Integer createby;

    @Column(name = "createdate")
    private Instant createdate;

    @Column(name = "modifyby")
    private Integer modifyby;

    @Column(name = "modifydate")
    private Instant modifydate;

    @Size(max = 200)
    @Column(name = "wh_code_inpartner", length = 200)
    private String whCodeInpartner;

}