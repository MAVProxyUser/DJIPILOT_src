package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSendDrawTrajectory extends DataBase implements DJIDataSyncListener {
    private boolean jSY;
    private static DataEyeSendDrawTrajectory krb;
    private byte krc;
    private byte krd;
    private byte kre;
    private short[] krf;

    static {
    }

    public DataEyeSendDrawTrajectory() {
        this.krc = 0;
        this.krd = 0;
        this.jSY = false;
        this.kre = 0;
        this.krf = null;
    }

    public DataEyeSendDrawTrajectory Wwwwwwwwwwwwwww(byte b) {
        this.kre = b;
        return this;
    }

    public DataEyeSendDrawTrajectory Wwwwwwwwwwwwwwww(byte b) {
    }

    public DataEyeSendDrawTrajectory Wwwwwwwwwwwwwwwww(byte b) {
    }

    public DataEyeSendDrawTrajectory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeSendDrawTrajectory getInstance() {
    }

    public DataEyeSendDrawTrajectory sc(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

