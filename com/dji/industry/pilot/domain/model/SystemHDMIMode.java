package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SystemHDMIMode extends Enum {
    public static final enum SystemHDMIMode CAMERA;
    public static final enum SystemHDMIMode FPV;
    public static final enum SystemHDMIMode SAME;
    private static final SystemHDMIMode[] dpd;
    private int value;

    static {
    }

    private SystemHDMIMode(String s, int v, int v1) {
    }

    public static SystemHDMIMode find(int v) {
    }

    public int value() {
    }

    public static SystemHDMIMode valueOf(String s) {
    }

    public static SystemHDMIMode[] values() {
        return (SystemHDMIMode[])SystemHDMIMode.dpd.clone();
    }
}

