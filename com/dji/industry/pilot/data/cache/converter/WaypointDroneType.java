package com.dji.industry.pilot.data.cache.converter;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointDroneType extends Enum {
    public static final enum WaypointDroneType COMMON;
    public static final enum WaypointDroneType P4R;
    public static final enum WaypointDroneType PM430;
    public static final enum WaypointDroneType WM247;
    private static final WaypointDroneType[] cCW;
    private int value;

    static {
    }

    private WaypointDroneType(String s, int v, int v1) {
    }

    public static WaypointDroneType find(int v) {
    }

    public int value() {
    }

    public static WaypointDroneType valueOf(String s) {
        return (WaypointDroneType)Enum.valueOf(WaypointDroneType.class, s);
    }

    public static WaypointDroneType[] values() {
    }
}

