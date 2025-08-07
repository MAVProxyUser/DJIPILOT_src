package dji.internal.logics.calibration;

import android.os.Handler;
import dji.common.remotecontroller.CalibrationState;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.midware.data.model.P3.DataRcSetCalibration.MODE;
import java.util.ArrayList;

public abstract class DJIRemoteControllerCalibrationLogics {
    protected Handler handler;
    protected MODE jzC;
    protected ArrayList jzD;
    protected DJIRemoteControllerCalibrationController jzE;

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationCallback calibrationCallback0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationCallback calibrationCallback0) {
    }

    protected void aEP() {
    }

    protected DJIRemoteControllerCalibrationController daS() {
    }

    protected void destroy() {
    }

    protected void init() {
    }

    public void onEvent3MainThread(DataRcGetPushParams dataRcGetPushParams0) {
    }

    protected CalibrationState pU(boolean z) {
        DJIRemoteControllerCalibrationController dJIRemoteControllerCalibrationController0 = this.jzE;
        return dJIRemoteControllerCalibrationController0 == null ? CalibrationState.find(this.jzC.value()) : CalibrationState.find(dJIRemoteControllerCalibrationController0.pS(z).value());
    }

    protected void pV(boolean z) {
    }
}

