package com.dji.industry.pilot.playback.data.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CustomCameraType extends Enum {
    public static final enum CustomCameraType SCREEN;
    public static final enum CustomCameraType SUPER;
    public static final enum CustomCameraType THRM;
    public static final enum CustomCameraType UNKNOWN;
    public static final enum CustomCameraType WIDE;
    public static final enum CustomCameraType ZOOM;
    private int data;
    private static final CustomCameraType[] geI;

    static {
    }

    private CustomCameraType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static CustomCameraType find(int v) {
    }

    public int value() {
        return this.data;
    }

    public static CustomCameraType valueOf(String s) {
    }

    public static CustomCameraType[] values() {
    }
}

