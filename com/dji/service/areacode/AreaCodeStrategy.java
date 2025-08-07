package com.dji.service.areacode;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AreaCodeStrategy extends Enum {
    public static final enum AreaCodeStrategy DATA_CHANGE;
    public static final enum AreaCodeStrategy DRONE_GPS;
    public static final enum AreaCodeStrategy IP;
    public static final enum AreaCodeStrategy MCC;
    public static final enum AreaCodeStrategy NEAR_CITY;
    public static final enum AreaCodeStrategy NULL_VALUE;
    public static final enum AreaCodeStrategy PHONE_GPS;
    String areaCode;
    private static final AreaCodeStrategy[] hnw;

    static {
    }

    private AreaCodeStrategy(String s, int v) {
    }

    public static AreaCodeStrategy getBest() {
    }

    public static AreaCodeStrategy valueOf(String s) {
    }

    public static AreaCodeStrategy[] values() {
    }
}

