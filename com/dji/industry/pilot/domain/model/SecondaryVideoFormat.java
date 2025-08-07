package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SecondaryVideoFormat extends Enum {
    public static final enum SecondaryVideoFormat RESOLUTION_1080I_50FPS;
    public static final enum SecondaryVideoFormat RESOLUTION_1080I_60FPS;
    public static final enum SecondaryVideoFormat RESOLUTION_1080P_24FPS;
    public static final enum SecondaryVideoFormat RESOLUTION_1080P_25FPS;
    public static final enum SecondaryVideoFormat RESOLUTION_1080P_30FPS;
    public static final enum SecondaryVideoFormat RESOLUTION_1080P_50FPS;
    public static final enum SecondaryVideoFormat RESOLUTION_1080P_60FPS;
    public static final enum SecondaryVideoFormat RESOLUTION_720P_24FPS;
    public static final enum SecondaryVideoFormat RESOLUTION_720P_25FPS;
    public static final enum SecondaryVideoFormat RESOLUTION_720P_30FPS;
    public static final enum SecondaryVideoFormat RESOLUTION_720P_50FPS;
    public static final enum SecondaryVideoFormat RESOLUTION_720P_60FPS;
    public static final enum SecondaryVideoFormat UNKNOWN;
    private static final SecondaryVideoFormat[] doY;
    private int value;

    static {
        SecondaryVideoFormat.RESOLUTION_720P_60FPS = new SecondaryVideoFormat("RESOLUTION_720P_60FPS", 0, 0);
        SecondaryVideoFormat.RESOLUTION_720P_50FPS = new SecondaryVideoFormat("RESOLUTION_720P_50FPS", 1, 1);
        SecondaryVideoFormat.RESOLUTION_1080I_60FPS = new SecondaryVideoFormat("RESOLUTION_1080I_60FPS", 2, 2);
        SecondaryVideoFormat.RESOLUTION_1080I_50FPS = new SecondaryVideoFormat("RESOLUTION_1080I_50FPS", 3, 3);
        SecondaryVideoFormat.RESOLUTION_1080P_60FPS = new SecondaryVideoFormat("RESOLUTION_1080P_60FPS", 4, 4);
        SecondaryVideoFormat.RESOLUTION_1080P_50FPS = new SecondaryVideoFormat("RESOLUTION_1080P_50FPS", 5, 5);
        SecondaryVideoFormat.RESOLUTION_1080P_30FPS = new SecondaryVideoFormat("RESOLUTION_1080P_30FPS", 6, 6);
        SecondaryVideoFormat.RESOLUTION_1080P_24FPS = new SecondaryVideoFormat("RESOLUTION_1080P_24FPS", 7, 7);
        SecondaryVideoFormat.RESOLUTION_1080P_25FPS = new SecondaryVideoFormat("RESOLUTION_1080P_25FPS", 8, 8);
        SecondaryVideoFormat.RESOLUTION_720P_30FPS = new SecondaryVideoFormat("RESOLUTION_720P_30FPS", 9, 9);
        SecondaryVideoFormat.RESOLUTION_720P_25FPS = new SecondaryVideoFormat("RESOLUTION_720P_25FPS", 10, 10);
        SecondaryVideoFormat.RESOLUTION_720P_24FPS = new SecondaryVideoFormat("RESOLUTION_720P_24FPS", 11, 11);
        SecondaryVideoFormat.UNKNOWN = new SecondaryVideoFormat("UNKNOWN", 12, 0xFF);
        SecondaryVideoFormat.doY = new SecondaryVideoFormat[]{SecondaryVideoFormat.RESOLUTION_720P_60FPS, SecondaryVideoFormat.RESOLUTION_720P_50FPS, SecondaryVideoFormat.RESOLUTION_1080I_60FPS, SecondaryVideoFormat.RESOLUTION_1080I_50FPS, SecondaryVideoFormat.RESOLUTION_1080P_60FPS, SecondaryVideoFormat.RESOLUTION_1080P_50FPS, SecondaryVideoFormat.RESOLUTION_1080P_30FPS, SecondaryVideoFormat.RESOLUTION_1080P_24FPS, SecondaryVideoFormat.RESOLUTION_1080P_25FPS, SecondaryVideoFormat.RESOLUTION_720P_30FPS, SecondaryVideoFormat.RESOLUTION_720P_25FPS, SecondaryVideoFormat.RESOLUTION_720P_24FPS, SecondaryVideoFormat.UNKNOWN};
    }

    private SecondaryVideoFormat(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    private boolean _equals(int v) {
    }

    public static SecondaryVideoFormat find(int v) {
        SecondaryVideoFormat secondaryVideoFormat0 = SecondaryVideoFormat.UNKNOWN;
        for(int v1 = 0; v1 < SecondaryVideoFormat.values().length; ++v1) {
            if(SecondaryVideoFormat.values()[v1]._equals(v)) {
                return SecondaryVideoFormat.values()[v1];
            }
        }
        return secondaryVideoFormat0;
    }

    public int value() {
        return this.value;
    }

    public static SecondaryVideoFormat valueOf(String s) {
    }

    public static SecondaryVideoFormat[] values() {
    }
}

