package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeUavStatePushSwitch extends DataBase implements DJIDataSyncListener {
    private boolean isOpen;
    private static DataEyeUavStatePushSwitch ksC;

    private DataEyeUavStatePushSwitch() {
        this.isOpen = false;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeUavStatePushSwitch getInstance() {
    }

    public boolean isOpen() {
    }

    public DataEyeUavStatePushSwitch sg(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

