package dji.midware.data.model.P3;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonGetPushAppGpsConfig extends DataBase implements DJIDataSyncListener {
    private Ccode ResponseCode;
    private static DataCommonGetPushAppGpsConfig instance;
    private boolean isStart;
    private int pushInterval;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCommonGetPushAppGpsConfig getInstance() {
    }

    public int getPushInterval() {
    }

    public boolean isStart() {
    }

    public void setResponseCode(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

