package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCenterGetBatteryHistory extends DataBase implements DJIDataSyncListener {
    private final int[] mHistories;
    private static DataCenterGetBatteryHistory mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int[] getHistory() {
    }

    public long[] getHistoryLong() {
    }

    public static DataCenterGetBatteryHistory getInstance() {
    }

    public void resetHistory() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

