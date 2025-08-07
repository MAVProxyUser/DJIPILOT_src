package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CommonPosition extends Enum {
    public static final enum CommonPosition BOTTOM;
    public static final enum CommonPosition BOTTOM_LEFT;
    public static final enum CommonPosition BOTTOM_RIGHT;
    public static final enum CommonPosition LEFT;
    public static final enum CommonPosition RIGHT;
    public static final enum CommonPosition TOP;
    public static final enum CommonPosition TOP_LEFT;
    public static final enum CommonPosition TOP_RIGHT;
    public static final enum CommonPosition UNKNOWN;
    private static final CommonPosition[] dln;
    private int value;

    static {
    }

    private CommonPosition(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static CommonPosition find(int v) {
    }

    public int value() {
    }

    public static CommonPosition valueOf(String s) {
    }

    public static CommonPosition[] values() {
    }
}

