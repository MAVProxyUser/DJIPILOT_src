package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSmartBatteryForceShutDown extends DataBase implements DJIDataSyncListener {
    private int index;
    private static DataSmartBatteryForceShutDown kFy;

    static {
    }

    public DataSmartBatteryForceShutDown PR(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getIndex() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public static DataSmartBatteryForceShutDown getInstance() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

