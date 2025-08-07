package dji.midware.data.model.P3;

import android.util.Log;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiGetPassword extends DataBase implements DJIDataSyncListener {
    private boolean isFromLongan;
    private static DataWifiGetPassword mInstance;

    static {
    }

    public DataWifiGetPassword() {
        this.isFromLongan = false;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiGetPassword getInstance() {
    }

    public String getPassword() {
    }

    public DataWifiGetPassword setFromLongan(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        Log.v("Get", "change");
        this.isFromLongan = false;
        super.setRecData(arr_b);
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

