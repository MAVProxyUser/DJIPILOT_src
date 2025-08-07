package com.dji.industry.pilot.playback.data.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PhotoPanoramaMode extends Enum {
    public static final enum PhotoPanoramaMode PANORAMA_MODE_180;
    public static final enum PhotoPanoramaMode PANORAMA_MODE_1X3;
    public static final enum PhotoPanoramaMode PANORAMA_MODE_3X1;
    public static final enum PhotoPanoramaMode PANORAMA_MODE_3X3;
    public static final enum PhotoPanoramaMode PANORAMA_MODE_SPHERE;
    public static final enum PhotoPanoramaMode PANORAMA_MODE_SUPER_RESOLUTION;
    public static final enum PhotoPanoramaMode UNKNOWN;
    private static final PhotoPanoramaMode[] gfa;
    private final int value;

    static {
    }

    private PhotoPanoramaMode(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static PhotoPanoramaMode find(int v) {
    }

    public int value() {
    }

    public static PhotoPanoramaMode valueOf(String s) {
    }

    public static PhotoPanoramaMode[] values() {
        return (PhotoPanoramaMode[])PhotoPanoramaMode.gfa.clone();
    }
}

