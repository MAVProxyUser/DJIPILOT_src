package dji.internal.logics.calibration;

import dji.midware.data.model.P3.DataRcGetPushParams;

public class RemoteControllerCalibrationInfo {
    private final int jhu;
    private final int jhv;
    private final int jhw;
    private final int jhx;
    private final int jzL;
    private final int jzM;
    private final int jzN;
    private final int jzO;
    private final int jzP;

    public RemoteControllerCalibrationInfo(DataRcGetPushParams dataRcGetPushParams0) {
    }

    public int daW() {
    }

    public int getAileron() {
    }

    public int getElevator() {
    }

    public int getGyroValue() {
        return this.jzL;
    }

    public int getLeftLeverValue() {
    }

    public int getRightGyroValue() {
        return this.jzM;
    }

    public int getRightLeverValue() {
    }

    public int getRudder() {
    }

    public int getThrottle() {
    }
}

