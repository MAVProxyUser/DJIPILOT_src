package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetBatteryValidStste extends DataBase implements DJIDataSyncListener {
    private boolean jtO;
    private static DataFlycSetBatteryValidStste kuz;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        int v = 2;
        byte[] arr_b = {0, 0};
        if(this.jtO) {
            v = 1;
        }
        arr_b[1] = (byte)v;
        this._sendData = arr_b;
    }

    public static DataFlycSetBatteryValidStste getInstance() {
    }

    public DataFlycSetBatteryValidStste sp(boolean z) {
    }

    public void start() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

