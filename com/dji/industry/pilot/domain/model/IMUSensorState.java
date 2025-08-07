package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class IMUSensorState extends Enum {
    public static final enum IMUSensorState BiasLarge;
    public static final enum IMUSensorState BiasMedium;
    public static final enum IMUSensorState BiasNormal;
    public static final enum IMUSensorState Calibrating;
    public static final enum IMUSensorState DataException;
    public static final enum IMUSensorState Disconnect;
    public static final enum IMUSensorState Failed;
    public static final enum IMUSensorState Motion;
    public static final enum IMUSensorState Unknown;
    public static final enum IMUSensorState WarmingUp;
    private int data;
    private static final IMUSensorState[] dmQ;

    static {
    }

    private IMUSensorState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static IMUSensorState find(int v) {
        IMUSensorState iMUSensorState0 = IMUSensorState.Unknown;
        for(int v1 = 0; v1 < IMUSensorState.values().length; ++v1) {
            if(IMUSensorState.values()[v1]._equals(v)) {
                return IMUSensorState.values()[v1];
            }
        }
        return iMUSensorState0;
    }

    public int value() {
        return this.data;
    }

    public static IMUSensorState valueOf(String s) {
    }

    public static IMUSensorState[] values() {
    }
}

