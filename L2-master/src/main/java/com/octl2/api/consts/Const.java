package com.octl2.api.consts;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Const {
    public static final String[] HEADER_LEVEL_1 = {"Province ID", "Province Name", "FFM ID", "FFM Name", "LM ID", "LM Name", "WH ID", "WH Name"};
    public static final String[] HEADER_LEVEL_2 = {"Province ID", "Province Name", "District ID", "District Name", "FFM ID", "FFM Name", "LM ID", "LM Name", "WH ID", "WH Name"};
    public static final String[] HEADER_LEVEL_3 = {"Province ID", "Province Name", "District ID", "District Name", "SubDistrict ID", "SubDistrict Name", "FFM ID", "FFM Name", "LM ID", "LM Name", "WH ID", "WH Name"};
    public static final int FULFILMENT_TYPE = 122 ;
        public static final int LAST_MILE_TYPE = 121 ;
    public static final int LEVEL_PROVINCE = 1;
    public static final int LEVEL_DISTRICT = 2;
    public static final int LEVEL_SUB_DISTRICT = 3;

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
