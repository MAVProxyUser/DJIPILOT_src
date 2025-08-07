package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiSetNoisyCheckAdapt extends DataBase implements DJIDataSyncListener {
    private static DataWifiSetNoisyCheckAdapt kGS;
    private boolean klF;
    private DeviceType mDeviceType;

    static {
    }

    public DataWifiSetNoisyCheckAdapt() {
        this.mDeviceType = DeviceType.WIFI_G;
        this.klF = false;
    }

    public DataWifiSetNoisyCheckAdapt Wwwwwwww(DeviceType deviceType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiSetNoisyCheckAdapt getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataWifiSetNoisyCheckAdapt un(boolean z) {
    }
}

