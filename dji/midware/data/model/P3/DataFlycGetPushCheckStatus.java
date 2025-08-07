package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;

public class DataFlycGetPushCheckStatus extends DataBase {
    private static DataFlycGetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getAccDataStatus() {
    }

    public boolean getAircraftAttiStatus() {
    }

    public boolean getBarometerDataStatus() {
    }

    public boolean getBarometerInitStatus() {
    }

    public boolean getDataLoggerStatus() {
        return DataOsdGetPushCommon.getInstance().getFlycVersion() >= 4 ? (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 12 & 1) == 1 : false;
    }

    public boolean getGyroscopeStatus() {
        return DataOsdGetPushCommon.getInstance().getFlycVersion() >= 4 ? (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 8 & 1) == 1 : false;
    }

    public boolean getIMUAdvanceCaliStatus() {
    }

    public boolean getIMUBasicCaliStatus() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 1 & 1) == 1;
    }

    public boolean getIMUDataStatus() {
    }

    public boolean getIMUDirectionStatus() {
    }

    public boolean getIMUHorizontalCaliStatus() {
    }

    public boolean getIMUInitStatus() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 5 & 1) == 1;
    }

    public static DataFlycGetPushCheckStatus getInstance() {
    }

    public boolean getLastIMUAdvanceCaliStatus() {
    }

    public boolean getLastIMUBasicCaliStatus() {
    }

    public boolean getVersionStatus() {
    }

    public boolean isOK() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }
}

