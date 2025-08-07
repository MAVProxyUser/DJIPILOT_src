package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HomePointType extends Enum {
    public static final enum HomePointType AIRCRAFT;
    public static final enum HomePointType APP;
    public static final enum HomePointType FOLLOW;
    public static final enum HomePointType RC;
    private static final HomePointType[] dmP;
    private byte mValue;

    static {
    }

    private HomePointType(String s, int v, byte b) {
        super(s, v);
        this.mValue = 0;
        this.mValue = b;
    }

    public boolean equals(byte b) {
        return this.mValue == b;
    }

    public static HomePointType ofValue(byte b) {
    }

    public byte value() {
    }

    public static HomePointType valueOf(String s) {
    }

    public static HomePointType[] values() {
        return (HomePointType[])HomePointType.dmP.clone();
    }
}

