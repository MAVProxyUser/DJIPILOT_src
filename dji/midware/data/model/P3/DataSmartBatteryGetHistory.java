package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSmartBatteryGetHistory extends DataBase implements DJIDataSyncListener {
    private int index;
    private static DataSmartBatteryGetHistory mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public long[] getHistory() {
    }

    public int getIndex() {
    }

    public static DataSmartBatteryGetHistory getInstance() {
    }

    public int getResult() {
    }

    public DataSmartBatteryGetHistory setIndex(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

