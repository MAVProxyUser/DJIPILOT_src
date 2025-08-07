package com.dji.industry.pilot.missionflight.mapping.setting.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MappingCameraType extends Enum {
    public static final enum MappingCameraType GD610;
    public static final enum MappingCameraType OTHER;
    public static final enum MappingCameraType P4;
    public static final enum MappingCameraType P4A;
    public static final enum MappingCameraType P4P;
    public static final enum MappingCameraType P4PV2;
    public static final enum MappingCameraType P4R;
    public static final enum MappingCameraType WM245_ZOOM;
    public static final enum MappingCameraType WM246;
    public static final enum MappingCameraType WM247_IR;
    public static final enum MappingCameraType WM247_VISIBLE;
    public static final enum MappingCameraType X7_24MM;
    public static final enum MappingCameraType X7_35MM;
    private static final MappingCameraType[] fGO;
    private float focalLength;
    private float gsdBase;
    private int imageHeight;
    private int imageWidth;
    private String nameStr;
    private float sensorH;
    private float sensorW;

    static {
        MappingCameraType.P4 = new MappingCameraType("P4", 0, "Phantom 4", 3.6f, 6.2f, 4.65f, 2322.600098f, 0, 0);
        MappingCameraType.P4P = new MappingCameraType("P4P", 1, "Phantom 4 Pro", 8.8f, 13.13f, 8.76f, 3650.0f, 0, 0);
        MappingCameraType.P4R = new MappingCameraType("P4R", 2, "Phantom 4 RTK", 8.8f, 13.13f, 8.76f, 3650.0f, 0, 0);
        MappingCameraType.P4PV2 = new MappingCameraType("P4PV2", 3, "Phantom 4 Pro V2.0", 8.8f, 13.13f, 8.76f, 3650.0f, 0, 0);
        MappingCameraType.P4A = new MappingCameraType("P4A", 4, "Phantom 4 Advanced", 8.8f, 13.13f, 8.76f, 3650.0f, 0, 0);
        MappingCameraType.X7_24MM = new MappingCameraType("X7_24MM", 5, "X7 ( 24mm )", 24.0f, 23.5f, 15.7f, 0.0f, 6016, 4008);
        MappingCameraType.X7_35MM = new MappingCameraType("X7_35MM", 6, "X7 ( 35mm )", 35.0f, 23.5f, 15.7f, 0.0f, 6016, 4008);
        MappingCameraType.WM245_ZOOM = new MappingCameraType("WM245_ZOOM", 7, "Mavic 2 Enterprise Zoom", 4.4f, 5.57f, 4.17f, 0.0f, 4000, 3000);
        MappingCameraType.WM246 = new MappingCameraType("WM246", 8, "Mavic 2 Enterprise DUAL", 4.49f, 5.57f, 4.17f, 0.0f, 0xFD8, 3040);
        MappingCameraType.GD610 = new MappingCameraType("GD610", 9, "Zenmuse H20 WIDE", 4.5f, 6.29f, 4.71f, 0.0f, 0xFD8, 3040);
        MappingCameraType.WM247_VISIBLE = new MappingCameraType("WM247_VISIBLE", 10, "Mavic 2 Enterprise Advanced Visible", 4.5f, 5.659f, 7.504f, 0.0f, 8000, 6000);
        MappingCameraType.WM247_IR = new MappingCameraType("WM247_IR", 11, "Mavic 2 Enterprise Advanced Thermal", 9.2f, 7.68f, 6.144f, 0.0f, 640, 510);
        MappingCameraType.OTHER = new MappingCameraType("OTHER", 12, "Custom Camera", 0.0f, 0.0f, 0.0f, 0.0f, 0, 0);
        MappingCameraType.fGO = new MappingCameraType[]{MappingCameraType.P4, MappingCameraType.P4P, MappingCameraType.P4R, MappingCameraType.P4PV2, MappingCameraType.P4A, MappingCameraType.X7_24MM, MappingCameraType.X7_35MM, MappingCameraType.WM245_ZOOM, MappingCameraType.WM246, MappingCameraType.GD610, MappingCameraType.WM247_VISIBLE, MappingCameraType.WM247_IR, MappingCameraType.OTHER};
    }

    private MappingCameraType(String s, int v, String s1, float f, float f1, float f2, float f3, int v1, int v2) {
    }

    public static boolean contains(String s) {
        MappingCameraType[] arr_mappingCameraType = MappingCameraType.values();
        for(int v = 0; v < arr_mappingCameraType.length; ++v) {
            if(arr_mappingCameraType[v].nameStr.equals(s)) {
                return true;
            }
        }
        return false;
    }

    public static MappingCameraType find(String s) {
    }

    public float getFocalLength() {
    }

    public float getGsdBase() {
    }

    public int getImageHeight() {
        return this.imageHeight;
    }

    public int getImageWidth() {
    }

    public String getNameStr() {
    }

    public float getSensorH() {
    }

    public float getSensorW() {
    }

    public String getShowName() {
    }

    public static boolean isP4Series(MappingCameraType mappingCameraType0) {
    }

    public static MappingCameraType valueOf(String s) {
    }

    public static MappingCameraType[] values() {
    }
}

