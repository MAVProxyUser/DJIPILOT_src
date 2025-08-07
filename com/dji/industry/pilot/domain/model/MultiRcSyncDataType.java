package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MultiRcSyncDataType extends Enum {
    public static final enum MultiRcSyncDataType MULTI_RC_CAN_SURPASS_FCA_ACK;
    public static final enum MultiRcSyncDataType MULTI_RC_CAN_SURPASS_FCA_REQUEST;
    public static final enum MultiRcSyncDataType MULTI_RC_GET_OTHER_RC_LOCATION;
    public static final enum MultiRcSyncDataType MULTI_RC_GIMBAL_STABILIZATION_STATE;
    public static final enum MultiRcSyncDataType MULTI_RC_OTHER_RC_LOCATION;
    public static final enum MultiRcSyncDataType MULTI_RC_RTK_BASE_STATION_LOW_BATTERY_VALUE;
    public static final enum MultiRcSyncDataType MULTI_RC_RTK_TYPE;
    public static final enum MultiRcSyncDataType MULTI_RC_SET_HOME_POINT;
    public static final enum MultiRcSyncDataType MULTI_RC_SURPASS_LOCKED_FCA;
    public static final enum MultiRcSyncDataType MULTI_RC_TRACK_INFO_SYNC_REQUEST;
    public static final enum MultiRcSyncDataType MULTI_RC_TRACK_PIN_POINT;
    public static final enum MultiRcSyncDataType MULTI_RC_TRACK_RNG_STATE;
    public static final enum MultiRcSyncDataType UNKNOWN;
    private static final MultiRcSyncDataType[] dnC;
    private int value;

    static {
    }

    private MultiRcSyncDataType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static MultiRcSyncDataType find(int v) {
    }

    public int value() {
    }

    public static MultiRcSyncDataType valueOf(String s) {
    }

    public static MultiRcSyncDataType[] values() {
    }
}

