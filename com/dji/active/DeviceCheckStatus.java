package com.dji.active;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DeviceCheckStatus extends Enum {
    public static final enum DeviceCheckStatus Finish;
    public static final enum DeviceCheckStatus Need;
    public static final enum DeviceCheckStatus NeedButCanNot;
    public static final enum DeviceCheckStatus NotGet;
    public static final enum DeviceCheckStatus SmuggleCanActive;
    public static final enum DeviceCheckStatus SmuggleCanNotActive;
    private static final DeviceCheckStatus[] bGq;

    static {
    }

    private DeviceCheckStatus(String s, int v) {
    }

    public static DeviceCheckStatus valueOf(String s) {
    }

    public static DeviceCheckStatus[] values() {
    }
}

