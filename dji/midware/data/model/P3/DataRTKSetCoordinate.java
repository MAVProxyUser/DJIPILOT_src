package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRTKSetCoordinate extends DataBase implements DJIDataSyncListener {
    private int dataType;
    private DeviceType receiver;
    private int receiverId;

    public DataRTKSetCoordinate() {
        this.receiver = DeviceType.OSD;
        this.receiverId = 0;
    }

    public DataRTKSetCoordinate OZ(int v) {
    }

    public DataRTKSetCoordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

