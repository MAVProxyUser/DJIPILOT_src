package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGimbalPushBatteryInfo extends DataBase {
    private static DataGimbalPushBatteryInfo kwC;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int duH() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public static DataGimbalPushBatteryInfo getInstance() {
    }
}

