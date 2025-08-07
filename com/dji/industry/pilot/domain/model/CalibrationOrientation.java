package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CalibrationOrientation extends Enum {
    public static final enum CalibrationOrientation BOTTOM_DOWN;
    public static final enum CalibrationOrientation LEFT_DOWN;
    public static final enum CalibrationOrientation NOSE_DOWN;
    public static final enum CalibrationOrientation RIGHT_DOWN;
    public static final enum CalibrationOrientation TAIL_DOWN;
    public static final enum CalibrationOrientation TOP_DOWN;
    public static final enum CalibrationOrientation UNKNOWN;
    private int data;
    private static final CalibrationOrientation[] dkW;

    static {
    }

    private CalibrationOrientation(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static CalibrationOrientation find(int v) {
    }

    public int value() {
    }

    public static CalibrationOrientation valueOf(String s) {
    }

    public static CalibrationOrientation[] values() {
        return (CalibrationOrientation[])CalibrationOrientation.dkW.clone();
    }
}

