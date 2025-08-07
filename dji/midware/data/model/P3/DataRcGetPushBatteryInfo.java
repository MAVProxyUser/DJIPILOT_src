package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class DataRcGetPushBatteryInfo extends DJICommonDataBase {
    private static DataRcGetPushBatteryInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getBattery() {
    }

    public int getBatteryVolume() {
        return (int)(((Integer)this.get(0, 4, Integer.class)));
    }

    public static DataRcGetPushBatteryInfo getInstance() {
    }

    public int getSecondeBattery() {
    }

    public boolean isBatteryValid() {
    }

    public boolean isCharging() {
    }
}

