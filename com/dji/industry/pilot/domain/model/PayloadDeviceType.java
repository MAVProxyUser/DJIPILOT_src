package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PayloadDeviceType extends Enum {
    public static final enum PayloadDeviceType GD620;
    public static final enum PayloadDeviceType SkyPort1;
    public static final enum PayloadDeviceType SkyPort2;
    public static final enum PayloadDeviceType Unknown;
    private int data;
    private static final PayloadDeviceType[] dnG;

    static {
    }

    private PayloadDeviceType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static PayloadDeviceType find(int v) {
    }

    public int value() {
    }

    public static PayloadDeviceType valueOf(String s) {
    }

    public static PayloadDeviceType[] values() {
    }
}

