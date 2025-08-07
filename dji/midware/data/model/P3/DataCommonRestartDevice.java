package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonRestartDevice extends DataBase implements DJIDataSyncListener {
    private static DataCommonRestartDevice instance;
    private int mDelay;
    private int mEncrypt;
    private int mReceiveId;
    private DeviceType mReceiveType;
    private int mRestartType;

    static {
    }

    public DataCommonRestartDevice() {
        this.mEncrypt = 0;
        this.mReceiveType = DeviceType.RC;
        this.mReceiveId = 0;
        this.mRestartType = 0;
        this.mDelay = 0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCommonRestartDevice getInstance() {
    }

    public DataCommonRestartDevice setDelay(int v) {
    }

    public DataCommonRestartDevice setReceiveId(int v) {
    }

    public DataCommonRestartDevice setReceiveType(DeviceType deviceType0) {
    }

    public DataCommonRestartDevice setRestartType(int v) {
        this.mRestartType = v;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

