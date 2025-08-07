package dji.midware.data.model.litchis;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public abstract class DataAppRequest extends DataBase implements DJIDataSyncListener {
    protected DeviceType deviceType;

    public DataAppRequest Wwwwww(DeviceType deviceType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

