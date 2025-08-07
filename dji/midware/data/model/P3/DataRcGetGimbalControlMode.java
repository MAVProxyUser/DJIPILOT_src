package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetGimbalControlMode extends DataBase implements DJIDataSyncListener {
    private static DataRcGetGimbalControlMode instance;
    private MODE mode;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetGimbalControlMode getInstance() {
    }

    public MODE getMode() {
        return this.mode;
    }

    public void setMode(MODE dataRcSetGimbalControlMode$MODE0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

