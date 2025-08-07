package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiGetAuthCode extends DataBase implements DJIDataSyncListener {
    private String mAuthCode;
    private static DataWifiGetAuthCode mInstance;
    private String mMasterId;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getAuthCode() {
    }

    public static DataWifiGetAuthCode getInstance() {
    }

    public DataWifiGetAuthCode setMasterId(String s) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

