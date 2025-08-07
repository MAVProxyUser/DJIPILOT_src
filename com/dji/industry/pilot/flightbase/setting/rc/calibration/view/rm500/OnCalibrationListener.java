package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500;

public interface OnCalibrationListener {
    public @interface RcPartType {
    }

    public static final int emI;
    public static final int emJ;

    void pl(int arg1);

    void pm(int arg1);
}

