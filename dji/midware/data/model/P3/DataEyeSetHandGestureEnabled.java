package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSetHandGestureEnabled extends DataBase implements DJIDataSyncListener {
    private boolean enabled;
    private static DataEyeSetHandGestureEnabled krn;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeSetHandGestureEnabled getInstance() {
    }

    public DataEyeSetHandGestureEnabled sd(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

