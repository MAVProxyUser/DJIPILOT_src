package com.dji.active.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIActiveFailType extends Enum {
    private static final DJIActiveFailType[] $VALUES;
    public static final enum DJIActiveFailType ErrorSN;
    public static final enum DJIActiveFailType FirmwareNotMatch;
    public static final enum DJIActiveFailType LocalMcFail;
    public static final enum DJIActiveFailType NoConnectMc;
    public static final enum DJIActiveFailType NoStart;
    public static final enum DJIActiveFailType Noerror;
    public static final enum DJIActiveFailType ServerBackFail;
    public static final enum DJIActiveFailType ServerBackFail_1105;
    public static final enum DJIActiveFailType ServerNoAvailableDevices;
    public static final enum DJIActiveFailType UserInfoError;
    public int descIds;
    public int index;

    static {
    }

    private DJIActiveFailType(String s, int v, int v1, int v2) {
    }

    public static DJIActiveFailType valueOf(String s) {
    }

    public static DJIActiveFailType[] values() {
        return (DJIActiveFailType[])DJIActiveFailType.$VALUES.clone();
    }
}

