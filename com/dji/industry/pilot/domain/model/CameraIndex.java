package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CameraIndex extends Enum {
    public static final enum CameraIndex ALL;
    public static final enum CameraIndex CAMERA_1;
    public static final enum CameraIndex CAMERA_2;
    public static final enum CameraIndex CAMERA_3;
    public static final enum CameraIndex CAMERA_SLAVE;
    public static final enum CameraIndex CAMERA_XT2;
    public static final enum CameraIndex FPV;
    public static final enum CameraIndex UNKNOWN;
    private static final CameraIndex[] dkY;
    private int value;

    static {
    }

    private CameraIndex(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static CameraIndex find(int v) {
    }

    public static CameraIndex getCameraIndexWithGimbalIndex(int v) {
        if(v == 0) {
            return CameraIndex.CAMERA_1;
        }
        switch(v) {
            case 1: {
                return CameraIndex.CAMERA_2;
            }
            case 2: {
                return CameraIndex.CAMERA_3;
            }
            default: {
                return CameraIndex.UNKNOWN;
            }
        }
    }

    public int gimbalIndex() {
    }

    public boolean isCamera() {
    }

    public String locName() {
    }

    public int value() {
    }

    public static CameraIndex valueOf(String s) {
    }

    public static CameraIndex[] values() {
    }

    class com.dji.industry.pilot.domain.model.CameraIndex.1 {
        static final int[] dfs;

        static {
        }
    }

}

