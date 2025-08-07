package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CalibrationState extends Enum {
    public static final enum CalibrationState CALIBRATING;
    public static final enum CalibrationState FAILED;
    public static final enum CalibrationState NONE;
    public static final enum CalibrationState SUCCESSFUL;
    public static final enum CalibrationState UNKNOWN;
    private int data;
    private static final CalibrationState[] dkX;

    static {
    }

    private CalibrationState(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static CalibrationState convertIMUCalibrationStatus(int v) {
    }

    public static CalibrationState find(int v) {
    }

    public int value() {
    }

    public static CalibrationState valueOf(String s) {
    }

    public static CalibrationState[] values() {
    }
}

