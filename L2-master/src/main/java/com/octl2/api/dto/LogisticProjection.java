package com.octl2.api.dto;

public interface LogisticProjection {
    Integer getProvinceId();
    String getProvinceName();
    Integer getLocationId();
    String getLocationName();

    Integer getFfmId();
    String getFfmName();
    String getFfmShortname();

    Integer getLmId();
    String getLmName();
    String getLmShortname();

    Integer getWhId();
    String getWhName();
    String getWhShortname();
}
