package dji.internal.logics.calibration;

import dji.midware.data.model.P3.DataRcSetCalibration.MODE;
import dji.midware.data.model.P3.DataRcSetCalibration;
import dji.midware.interfaces.DJIDataCallBack;

public abstract class DJIRemoteControllerCalibrationController {
    protected boolean isConnected;
    protected boolean isStart;
    protected DataRcSetCalibration jzA;
    protected DJIDataCallBack jzB;
    private MODE jzC;

    public DJIRemoteControllerCalibrationController() {
        this.jzA = null;
        this.jzB = null;
        this.isStart = false;
        this.isConnected = false;
        this.jzC = MODE.OTHER;
    }

    protected boolean hasStart() {
    }

    protected abstract void init();

    protected MODE pS(boolean z) {
        return this.jzC;
    }

    protected void pT(boolean z) {
    }

    protected void start() {
    }

    protected void stop() {
    }
}

