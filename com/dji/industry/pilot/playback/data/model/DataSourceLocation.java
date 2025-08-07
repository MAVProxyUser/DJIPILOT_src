package com.dji.industry.pilot.playback.data.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DataSourceLocation extends Enum {
    public static final enum DataSourceLocation CAMERA_1;
    public static final enum DataSourceLocation CAMERA_2;
    public static final enum DataSourceLocation CAMERA_3;
    public static final enum DataSourceLocation LOCAL;
    public static final enum DataSourceLocation UNKNOWN;
    private static final DataSourceLocation[] geJ;
    private int mValue;

    static {
    }

    private DataSourceLocation(String s, int v, int v1) {
    }

    public static DataSourceLocation find(int v) {
    }

    public int value() {
    }

    public static DataSourceLocation valueOf(String s) {
        return (DataSourceLocation)Enum.valueOf(DataSourceLocation.class, s);
    }

    public static DataSourceLocation[] values() {
    }
}

