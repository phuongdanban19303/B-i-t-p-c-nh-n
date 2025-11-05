package com.octl2.api.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "bp_partner")
public class BpPartner {
    @Id
    @NotNull
    @Column(name = "partner_id", nullable = false)
    private Integer partnerId;

    @Column(name = "partner_type")
    private Integer partnerType;

    @Size(max = 50)
    @Column(name = "name", length = 50)
    private String name;

    @Size(max = 50)
    @Column(name = "shortname", length = 50)
    private String shortname;

    @Size(max = 50)
    @Column(name = "contact", length = 50)
    private String contact;

    @Size(max = 50)
    @Column(name = "phone", length = 50)
    private String phone;

    @Size(max = 50)
    @Column(name = "email", length = 50)
    private String email;

    @Size(max = 50)
    @Column(name = "address", length = 50)
    private String address;

    @Column(name = "modifyby")
    private Integer modifyby;

    @Column(name = "modifydate")
    private Instant modifydate;

    @Size(max = 300)
    @Column(name = "logo_path_01", length = 300)
    private String logoPath01;

    @Size(max = 300)
    @Column(name = "logo_path_02", length = 300)
    private String logoPath02;

    @Column(name = "type")
    private Integer type;

    @Column(name = "skill_level")
    private Integer skillLevel;

    @Column(name = "org_id")
    private Integer orgId;

}