package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonGetDeviceStatus extends DataBase implements DJIDataSyncListener {
    private static DataCommonGetDeviceStatus instance;
    private int mFirst;
    private int mReceiveId;
    private DeviceType mReceiveType;
    private int mSecond;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCommonGetDeviceStatus getInstance() {
    }

    public int getMode() {
        return ((int)(((Integer)this.get(1, 4, Integer.class)))) & 1;
    }

    public DataCommonGetDeviceStatus setReceiveId(int v) {
    }

    public DataCommonGetDeviceStatus setReceiveType(DeviceType deviceType0) {
    }

    public DataCommonGetDeviceStatus setVersioin(int v, int v1) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

