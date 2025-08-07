package com.dji.industry.pilot.missionflight.strip.setting.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class StripCameraType extends Enum {
    public static final enum StripCameraType GD610;
    public static final enum StripCameraType OTHER;
    public static final enum StripCameraType P4;
    public static final enum StripCameraType P4A;
    public static final enum StripCameraType P4P;
    public static final enum StripCameraType P4PV2;
    public static final enum StripCameraType P4R;
    public static final enum StripCameraType WM245_ZOOM;
    public static final enum StripCameraType WM246;
    public static final enum StripCameraType WM247_IR;
    public static final enum StripCameraType WM247_VISIBLE;
    public static final enum StripCameraType X7_24MM;
    public static final enum StripCameraType X7_35MM;
    private static final StripCameraType[] fKz;
    private float focalLength;
    private float gsdBase;
    private int imageHeight;
    private int imageWidth;
    private String nameStr;
    private float sensorH;
    private float sensorW;

    static {
    }

    private StripCameraType(String s, int v, String s1, float f, float f1, float f2, float f3, int v1, int v2) {
    }

    public static boolean contains(String s) {
        StripCameraType[] arr_stripCameraType = StripCameraType.values();
        for(int v = 0; v < arr_stripCameraType.length; ++v) {
            if(arr_stripCameraType[v].nameStr.equals(s)) {
                return true;
            }
        }
        return false;
    }

    public static StripCameraType find(String s) {
        StripCameraType[] arr_stripCameraType = StripCameraType.values();
        for(int v = 0; v < arr_stripCameraType.length; ++v) {
            StripCameraType stripCameraType0 = arr_stripCameraType[v];
            if(stripCameraType0.nameStr.equals(s)) {
                return stripCameraType0;
            }
        }
        return StripCameraType.OTHER;
    }

    public float getFocalLength() {
    }

    public float getGsdBase() {
    }

    public int getImageHeight() {
    }

    public int getImageWidth() {
    }

    public String getNameStr() {
    }

    public float getSensorH() {
    }

    public float getSensorW() {
        return this.sensorW;
    }

    public String getShowName() {
    }

    public static boolean isP4Series(StripCameraType stripCameraType0) {
    }

    public static StripCameraType valueOf(String s) {
    }

    public static StripCameraType[] values() {
        return (StripCameraType[])StripCameraType.fKz.clone();
    }
}

