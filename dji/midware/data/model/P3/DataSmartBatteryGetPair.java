package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSmartBatteryGetPair extends DataBase implements DJIDataSyncListener {
    private int index;
    private static DataSmartBatteryGetPair mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public byte[] getCheckSum() {
    }

    public int getCheckSumLen() {
    }

    public static DataSmartBatteryGetPair getInstance() {
    }

    public int getResult() {
    }

    public DataSmartBatteryGetPair setIndex(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

