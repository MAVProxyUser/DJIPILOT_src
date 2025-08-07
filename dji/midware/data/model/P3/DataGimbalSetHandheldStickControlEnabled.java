package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalSetHandheldStickControlEnabled extends DataBase implements DJIDataSyncListener {
    private static DataGimbalSetHandheldStickControlEnabled kwP;
    private boolean kwQ;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalSetHandheldStickControlEnabled getInstance() {
    }

    public DataGimbalSetHandheldStickControlEnabled sC(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

