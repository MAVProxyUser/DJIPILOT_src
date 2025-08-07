package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CompassCalibrationStatus extends Enum {
    public static final enum CompassCalibrationStatus FAILED;
    public static final enum CompassCalibrationStatus HORIZONTAL;
    public static final enum CompassCalibrationStatus NOT_CALIBRATING;
    public static final enum CompassCalibrationStatus SUCCESSFUL;
    public static final enum CompassCalibrationStatus UNKNOWN;
    public static final enum CompassCalibrationStatus VERTICAL;
    private int data;
    private static final CompassCalibrationStatus[] dlo;

    static {
        CompassCalibrationStatus.NOT_CALIBRATING = new CompassCalibrationStatus("NOT_CALIBRATING", 0, 4);
        CompassCalibrationStatus.HORIZONTAL = new CompassCalibrationStatus("HORIZONTAL", 1, 0);
        CompassCalibrationStatus.VERTICAL = new CompassCalibrationStatus("VERTICAL", 2, 1);
        CompassCalibrationStatus.SUCCESSFUL = new CompassCalibrationStatus("SUCCESSFUL", 3, 2);
        CompassCalibrationStatus.FAILED = new CompassCalibrationStatus("FAILED", 4, 3);
        CompassCalibrationStatus.UNKNOWN = new CompassCalibrationStatus("UNKNOWN", 5, 0xFF);
        CompassCalibrationStatus.dlo = new CompassCalibrationStatus[]{CompassCalibrationStatus.NOT_CALIBRATING, CompassCalibrationStatus.HORIZONTAL, CompassCalibrationStatus.VERTICAL, CompassCalibrationStatus.SUCCESSFUL, CompassCalibrationStatus.FAILED, CompassCalibrationStatus.UNKNOWN};
    }

    private CompassCalibrationStatus(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static CompassCalibrationStatus find(int v) {
        CompassCalibrationStatus compassCalibrationStatus0 = CompassCalibrationStatus.UNKNOWN;
        for(int v1 = 0; v1 < CompassCalibrationStatus.values().length; ++v1) {
            if(CompassCalibrationStatus.values()[v1]._equals(v)) {
                return CompassCalibrationStatus.values()[v1];
            }
        }
        return compassCalibrationStatus0;
    }

    public int value() {
    }

    public static CompassCalibrationStatus valueOf(String s) {
    }

    public static CompassCalibrationStatus[] values() {
    }
}

