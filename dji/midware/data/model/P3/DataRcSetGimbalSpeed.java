package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSetGimbalSpeed extends DataBase implements DJIDataSyncListener {
    private static DataRcSetGimbalSpeed kDi;
    private int pitch;
    private int roll;
    private int yaw;

    static {
    }

    public DataRcSetGimbalSpeed Pl(int v) {
    }

    public DataRcSetGimbalSpeed Pm(int v) {
    }

    public DataRcSetGimbalSpeed Pn(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcSetGimbalSpeed getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

