package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushDevicesState extends DataBase {
    private static DataOsdGetPushDevicesState instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdGetPushDevicesState getInstance() {
    }

    public boolean getSignalQuality(DeviceType deviceType0) {
    }
}

