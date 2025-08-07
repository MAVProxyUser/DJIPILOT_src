package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataWifiGetWifiFreqMode extends DataBase implements DJIDataSyncListener {
    private static DataWifiGetWifiFreqMode instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFreqMode() {
        int v = BytesUtil.Wwwwwwww(this._recData[0]);
        return v <= 0x7D ? v : v - 0x100;
    }

    public static DataWifiGetWifiFreqMode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

