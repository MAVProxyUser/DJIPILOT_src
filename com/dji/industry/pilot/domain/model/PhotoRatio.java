package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PhotoRatio extends Enum {
    public static final enum PhotoRatio RATIO_16_9;
    public static final enum PhotoRatio RATIO_3_2;
    public static final enum PhotoRatio RATIO_4_3;
    public static final enum PhotoRatio UNKNOWN;
    private static final PhotoRatio[] dnH;
    private final int ordinalValue;

    static {
    }

    private PhotoRatio(String s, int v, int v1) {
        super(s, v);
        this.ordinalValue = v1;
    }

    private boolean _equals(int v) {
    }

    public static PhotoRatio find(int v) {
        PhotoRatio photoRatio0 = PhotoRatio.UNKNOWN;
        for(int v1 = 0; v1 < PhotoRatio.values().length; ++v1) {
            if(PhotoRatio.values()[v1]._equals(v)) {
                return PhotoRatio.values()[v1];
            }
        }
        return photoRatio0;
    }

    public int value() {
    }

    public static PhotoRatio valueOf(String s) {
    }

    public static PhotoRatio[] values() {
    }
}

