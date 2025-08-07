package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataBaseSetting extends DataBase implements DJIDataSyncListener {
    protected int cmdId;
    protected CmdSet cmdSet;
    protected byte[] kiL;
    protected int mRepeatTime;
    protected int mTimeOut;
    protected DeviceType receiver;
    protected int value;

    public DataBaseSetting() {
        this.kiL = null;
        this.mTimeOut = 1000;
        this.mRepeatTime = 2;
    }

    public DataBaseSetting Jb(int v) {
    }

    public DataBaseSetting Jc(int v) {
    }

    public DataBaseSetting OO00000(byte[] arr_b) {
    }

    public DataBaseSetting Wwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    public DataBaseSetting Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdSet cmdSet0) {
    }

    public DataBaseSetting cw(int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

