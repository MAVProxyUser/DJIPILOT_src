package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500;

import dji.common.remotecontroller.CalibrationState;

public interface IRcCalibrationView {
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState arg1);

    boolean aKB();

    void removeListener();

    void reset();

    void setListener(OnCalibrationListener arg1);
}

