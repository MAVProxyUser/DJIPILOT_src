package com.dji.industry.pilot.data.cache.converter;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PointTurnMode extends Enum {
    public static final enum PointTurnMode AUTO;
    public static final enum PointTurnMode CLOCKWISE;
    public static final enum PointTurnMode COUNTER_CLOCKWISE;
    private static final PointTurnMode[] cCU;
    private int value;

    static {
    }

    private PointTurnMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static PointTurnMode find(int v) {
        PointTurnMode pointTurnMode0 = PointTurnMode.CLOCKWISE;
        for(int v1 = 0; v1 < PointTurnMode.values().length; ++v1) {
            if(PointTurnMode.values()[v1]._equals(v)) {
                return PointTurnMode.values()[v1];
            }
        }
        return pointTurnMode0;
    }

    public int value() {
        return this.value;
    }

    public static PointTurnMode valueOf(String s) {
    }

    public static PointTurnMode[] values() {
        return (PointTurnMode[])PointTurnMode.cCU.clone();
    }
}

