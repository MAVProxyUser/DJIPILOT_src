package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiSetPassword extends DataBase implements DJIDataSyncListener {
    private boolean isFromLongan;
    private static DataWifiSetPassword kGT;
    private byte[] kGU;

    static {
    }

    public DataWifiSetPassword Ooooooooo(byte[] arr_b) {
        this.kGU = arr_b;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiSetPassword getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataWifiSetPassword uo(boolean z) {
    }
}

