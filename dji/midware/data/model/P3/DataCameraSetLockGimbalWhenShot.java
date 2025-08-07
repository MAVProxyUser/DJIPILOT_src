package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetLockGimbalWhenShot extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetLockGimbalWhenShot klA;
    private boolean klB;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetLockGimbalWhenShot getInstance() {
    }

    public DataCameraSetLockGimbalWhenShot rr(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

