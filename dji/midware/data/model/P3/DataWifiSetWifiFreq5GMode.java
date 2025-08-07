package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiSetWifiFreq5GMode extends DataBase implements DJIDataSyncListener {
    private static DataWifiSetWifiFreq5GMode kHf;
    private int kHg;

    static {
    }

    public DataWifiSetWifiFreq5GMode Qo(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiSetWifiFreq5GMode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

