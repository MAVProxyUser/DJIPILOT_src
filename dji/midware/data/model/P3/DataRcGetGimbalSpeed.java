package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetGimbalSpeed extends DataBase implements DJIDataSyncListener {
    private static DataRcGetGimbalSpeed instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetGimbalSpeed getInstance() {
    }

    public int getPitch() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public int getRoll() {
    }

    public int getYaw() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

