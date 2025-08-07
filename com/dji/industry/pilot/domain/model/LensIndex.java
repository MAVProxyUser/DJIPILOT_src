package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LensIndex extends Enum {
    public static final enum LensIndex LENS_1;
    public static final enum LensIndex LENS_2;
    public static final enum LensIndex LENS_3;
    public static final enum LensIndex UNKNOWN;
    private static final LensIndex[] dmU;
    private int value;

    static {
    }

    private LensIndex(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static LensIndex find(int v) {
    }

    public int value() {
    }

    public static LensIndex valueOf(String s) {
        return (LensIndex)Enum.valueOf(LensIndex.class, s);
    }

    public static LensIndex[] values() {
    }
}

