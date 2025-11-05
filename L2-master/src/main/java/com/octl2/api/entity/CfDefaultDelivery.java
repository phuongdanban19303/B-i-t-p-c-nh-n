package com.octl2.api.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "cf_default_delivery")
public class CfDefaultDelivery {
    @Id
    @NotNull
    @Column(name = "cf_default_do_id", nullable = false)
    private Integer cfDefaultDoId;

    @Column(name = "org_id")
    private Integer orgId;

    @Column(name = "location_id")
    private Integer locationId;

    @Column(name = "ffm_id")
    private Integer ffmId;

    @Column(name = "lastmile_id")
    private Integer lastmileId;

    @Column(name = "warehouse_id")
    private Integer warehouseId;

    @Column(name = "createby")
    private Integer createby;

    @Column(name = "createdate")
    private Instant createdate;

    @Column(name = "modifyby")
    private Integer modifyby;

    @Column(name = "modifydate")
    private Instant modifydate;

}