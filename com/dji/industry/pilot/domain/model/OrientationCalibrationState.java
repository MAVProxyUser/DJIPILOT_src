package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class OrientationCalibrationState extends Enum {
    public static final enum OrientationCalibrationState CALIBRATING;
    public static final enum OrientationCalibrationState COMPLETED;
    public static final enum OrientationCalibrationState UNKNOWN;
    private int data;
    private static final OrientationCalibrationState[] dnF;

    static {
    }

    private OrientationCalibrationState(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static OrientationCalibrationState find(int v) {
    }

    public int value() {
    }

    public static OrientationCalibrationState valueOf(String s) {
    }

    public static OrientationCalibrationState[] values() {
    }
}

