package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonGetDeviceInfo extends DataBase implements DJIDataSyncListener {
    private int mReceiveId;
    private DeviceType mReceiveType;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getInfo() {
    }

    public boolean isHaveCcode() {
        return this._recData != null && this._recData[0] == 0;
    }

    public DataCommonGetDeviceInfo setReceiveId(int v) {
    }

    public DataCommonGetDeviceInfo setReceiveType(DeviceType deviceType0) {
        this.mReceiveType = deviceType0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public void start(DJIDataCallBack dJIDataCallBack0, int v, int v1) {
    }
}

