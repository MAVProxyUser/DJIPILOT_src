package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class Data2150GetPushCheckStatus extends DJICommonDataBase {
    private static Data2150GetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean doesBottomTofSensorHasCalibrationError() {
        return (((int)(((Integer)this.get(1, 1, Integer.class)))) & 2) == 2;
    }

    public boolean doesBottomTofSensorHasError() {
    }

    public boolean doesBottomVisionSensorHasCalibrationError() {
        return (((int)(((Integer)this.get(1, 1, Integer.class)))) & 1) == 1;
    }

    public boolean doesBottomVisionSensorHasError() {
    }

    public boolean doesFlightControllerReceiveingProcessHasError() {
    }

    public boolean doesFlightControllerSendingProcessHasError() {
    }

    public boolean doesFront3DTofSensorHasCalibrationError() {
    }

    public boolean doesFront3DTofSensorHasError() {
    }

    public boolean doesFrontVisionSensorHasCalibrationError() {
    }

    public boolean doesFrontVisionSensorHasError() {
    }

    public boolean doesGimbalReceiveingProcessHasError() {
    }

    public boolean doesMainCameraHasError() {
    }

    public boolean doesUSBHasError() {
    }

    public static Data2150GetPushCheckStatus getInstance() {
        Data2150GetPushCheckStatus data2150GetPushCheckStatus0;
        Class class0 = Data2150GetPushCheckStatus.class;
        synchronized(class0) {
            if(Data2150GetPushCheckStatus.instance == null) {
                Data2150GetPushCheckStatus.instance = new Data2150GetPushCheckStatus();
            }
            data2150GetPushCheckStatus0 = Data2150GetPushCheckStatus.instance;
        }
        return data2150GetPushCheckStatus0;
    }

    public boolean isAutoExposuringNotFunctional() {
    }

    public boolean isCrewProtectionDetected() {
    }

    public boolean isEisNotFunctional() {
    }

    public boolean isFusionNotFunctional() {
    }

    public boolean isMainCameraNotFunctional() {
        return (((int)(((Integer)this.get(3, 1, Integer.class)))) & 16) == 16;
    }

    public boolean isOANotFunctional() {
    }

    public boolean isVoNotFunctional() {
    }

    public boolean isWaterSurfaceDetected() {
    }

    public boolean isleonRTSystemNotFuntional() {
    }
}

