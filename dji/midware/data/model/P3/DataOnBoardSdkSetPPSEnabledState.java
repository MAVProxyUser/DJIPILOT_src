package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOnBoardSdkSetPPSEnabledState extends DataBase implements DJIDataSyncListener {
    private boolean powerOn;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataOnBoardSdkSetPPSEnabledState sR(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

