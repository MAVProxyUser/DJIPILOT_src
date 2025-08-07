package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SecondaryDisplayMode extends Enum {
    public static final enum SecondaryDisplayMode SOURCE_1_MAIN;
    public static final enum SecondaryDisplayMode SOURCE_1_ONLY;
    public static final enum SecondaryDisplayMode SOURCE_2_MAIN;
    public static final enum SecondaryDisplayMode SOURCE_2_ONLY;
    public static final enum SecondaryDisplayMode UNKNOWN;
    private static final SecondaryDisplayMode[] doX;
    private int sdkValue;
    private int value;

    static {
    }

    private SecondaryDisplayMode(String s, int v, int v1, int v2) {
    }

    private boolean _equals(int v) {
    }

    public static SecondaryDisplayMode find(int v) {
    }

    public int value() {
    }

    public static SecondaryDisplayMode valueOf(String s) {
    }

    public static SecondaryDisplayMode[] values() {
    }
}

