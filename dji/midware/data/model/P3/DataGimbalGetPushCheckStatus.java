package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;

public class DataGimbalGetPushCheckStatus extends DataBase {
    private static DataGimbalGetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getDataReceiveStatus() {
    }

    public boolean getGimbalAngleSensorInitError() {
    }

    public boolean getGimbalCalibrateForFactoryIsError() {
    }

    public boolean getGimbalPitchRotationError() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 14 & 1) == 1;
    }

    public boolean getGimbalReachMechanicalLimit() {
    }

    public boolean getGimbalRollRotationError() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 13 & 1) == 1;
    }

    public boolean getGimbalWholeCalibrateIsError() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 12 & 1) == 1;
    }

    public boolean getGyroscopeStatus() {
    }

    public boolean getIMUCalibrateMatchStatus() {
    }

    public static DataGimbalGetPushCheckStatus getInstance() {
    }

    public int getLimitStatus() {
    }

    public boolean getPitchStatus() {
    }

    public boolean getRollStatus() {
    }

    public boolean getVibrateStatus() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 10 & 1) == 1;
    }

    public boolean getYawStatus() {
    }

    public boolean hasException(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }
}

