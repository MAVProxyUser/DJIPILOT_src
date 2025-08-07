package com.dji.industry.pilot.playback.data.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PhotoGroupType extends Enum {
    public static final enum PhotoGroupType BURST;
    public static final enum PhotoGroupType INTERVAL;
    public static final enum PhotoGroupType NONE;
    public static final enum PhotoGroupType SINGLE;
    private static final PhotoGroupType[] geZ;

    static {
    }

    private PhotoGroupType(String s, int v) {
    }

    public static PhotoGroupType valueOf(String s) {
        return (PhotoGroupType)Enum.valueOf(PhotoGroupType.class, s);
    }

    public static PhotoGroupType[] values() {
    }
}

