package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdSetSdrStatus extends DataBase implements DJIDataSyncListener {
    private int deviceType;
    private int kAr;
    private static DataOsdSetSdrStatus kAv;

    static {
    }

    public DataOsdSetSdrStatus OH(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdSetSdrStatus getInstance() {
    }

    public DataOsdSetSdrStatus sZ(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

