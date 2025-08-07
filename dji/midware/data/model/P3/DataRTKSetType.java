package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRTKSetType extends DataBase implements DJIDataSyncListener {
    private int dataType;
    private DeviceType receiver;
    private int receiverId;

    public DataRTKSetType Pb(int v) {
    }

    public DataRTKSetType Wwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v) {
        this.receiver = deviceType0;
        this.receiverId = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

