package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class VideoResolution extends Enum {
    public static final enum VideoResolution NO_SSD_VIDEO;
    public static final enum VideoResolution RESOLUTION_1280x720;
    public static final enum VideoResolution RESOLUTION_1920x1080;
    public static final enum VideoResolution RESOLUTION_2704x1520;
    public static final enum VideoResolution RESOLUTION_2720x1530;
    public static final enum VideoResolution RESOLUTION_3840x1572;
    public static final enum VideoResolution RESOLUTION_3840x2160;
    public static final enum VideoResolution RESOLUTION_4096x2160;
    public static final enum VideoResolution RESOLUTION_4608x2160;
    public static final enum VideoResolution RESOLUTION_4608x2592;
    public static final enum VideoResolution RESOLUTION_5280x2160;
    public static final enum VideoResolution RESOLUTION_640x480;
    public static final enum VideoResolution RESOLUTION_640x512;
    public static final enum VideoResolution RESOLUTION_MAX;
    public static final enum VideoResolution UNKNOWN;
    private static final VideoResolution[] dpy;
    private final int value;

    static {
    }

    private VideoResolution(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static VideoResolution find(int v) {
    }

    public int value() {
    }

    public static VideoResolution valueOf(String s) {
    }

    public static VideoResolution[] values() {
    }
}

