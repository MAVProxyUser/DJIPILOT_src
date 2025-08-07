package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetNewControlFunction extends DataBase implements DJIDataSyncListener {
    private static DataRcGetNewControlFunction instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetNewControlFunction getInstance() {
    }

    public int getMainControlFunction() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public int getSlaveControlFunction() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

