package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRcGetPushCheckStatus extends DataBase {
    private static DataRcGetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetPushCheckStatus getInstance() {
    }

    public boolean getIs5_8ModuleInitError() {
    }

    public boolean getIsEncryptionError() {
    }

    public boolean getIsF330ModuleInitError() {
    }

    public boolean getIsFpgaInitError() {
    }

    public boolean getIsGpsInitError() {
    }

    public boolean getIsIdleTooLong() {
    }

    public boolean getIsRcBatteryTooLow() {
    }

    public boolean getIsRcOverHeat() {
    }

    public boolean getIsReseted() {
    }

    public boolean getNeedCalibration() {
    }

    public boolean isInStrongMagneticDistrub() {
    }

    public boolean isInWeakMageneticDistrub() {
    }

    public boolean isInWeakMageneticDistrubDetectedFromRC() {
    }
}

