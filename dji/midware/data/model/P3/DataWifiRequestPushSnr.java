package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiRequestPushSnr extends DataBase implements DJIDataSyncListener {
    private static DataWifiRequestPushSnr kGI;
    private boolean kGJ;
    private DeviceType mDeviceType;

    static {
    }

    public DataWifiRequestPushSnr() {
        this.mDeviceType = DeviceType.WIFI_G;
        this.kGJ = true;
    }

    public DataWifiRequestPushSnr Wwwwwwwww(DeviceType deviceType0) {
        this.mDeviceType = deviceType0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiRequestPushSnr getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataWifiRequestPushSnr ul(boolean z) {
    }
}

