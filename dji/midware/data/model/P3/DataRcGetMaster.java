package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetMaster extends DataBase implements DJIDataSyncListener {
    private static DataRcGetMaster instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetMaster getInstance() {
    }

    public MODE getMode() {
        return MODE.find(((int)(((Integer)this.get(0, 1, Integer.class)))) >> 6 & 3);
    }

    public boolean isConnected() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

