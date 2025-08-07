package com.dji.industry.pilot.data.cache.converter;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MissionType extends Enum {
    public static final enum MissionType Mapping2D;
    public static final enum MissionType Mapping3D;
    public static final enum MissionType Strip;
    public static final enum MissionType Waypoint;
    private static final MissionType[] cCS;
    private int value;

    static {
    }

    private MissionType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static MissionType find(int v) {
        MissionType missionType0 = MissionType.Waypoint;
        for(int v1 = 0; v1 < MissionType.values().length; ++v1) {
            if(MissionType.values()[v1]._equals(v)) {
                return MissionType.values()[v1];
            }
        }
        return missionType0;
    }

    public int value() {
    }

    public static MissionType valueOf(String s) {
    }

    public static MissionType[] values() {
        return (MissionType[])MissionType.cCS.clone();
    }
}

