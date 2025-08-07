package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeGetHandGestureEnabled extends DataBase implements DJIDataSyncListener {
    private static DataEyeGetHandGestureEnabled instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getEnabled() {
    }

    public static DataEyeGetHandGestureEnabled getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

