package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonGetRK3399SerialNumber extends DataBase implements DJIDataSyncListener {
    private int deviceType;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDataLen() {
    }

    public String getSerialNumber() {
    }

    public DataCommonGetRK3399SerialNumber setDeviceType(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

