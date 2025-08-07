package com.dji.industry.pilot.data.cache.converter;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MissionCreateType extends Enum {
    public static final enum MissionCreateType DRONE;
    public static final enum MissionCreateType MAP;
    private static final MissionCreateType[] cCR;
    private int value;

    static {
    }

    private MissionCreateType(String s, int v, int v1) {
    }

    public static MissionCreateType find(int v) {
    }

    public int getValue() {
    }

    public static MissionCreateType valueOf(String s) {
        return (MissionCreateType)Enum.valueOf(MissionCreateType.class, s);
    }

    public static MissionCreateType[] values() {
    }
}

