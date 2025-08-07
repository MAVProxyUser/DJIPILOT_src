package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdSetDebugVideo extends DataBase implements DJIDataSyncListener {
    private boolean isEnabled;
    private static DataOsdSetDebugVideo kzF;
    private int type;

    static {
    }

    public DataOsdSetDebugVideo OA(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdSetDebugVideo getInstance() {
    }

    public boolean isEnabled() {
    }

    public DataOsdSetDebugVideo sW(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

