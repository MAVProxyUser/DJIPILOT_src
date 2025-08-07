package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiSetWifiFrequency extends DataBase implements DJIDataSyncListener {
    private boolean isFromLongan;
    private int kHg;
    private static DataWifiSetWifiFrequency kHh;

    public DataWifiSetWifiFrequency Qp(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiSetWifiFrequency getInstance() {
        DataWifiSetWifiFrequency dataWifiSetWifiFrequency0;
        Class class0 = DataWifiSetWifiFrequency.class;
        synchronized(class0) {
            if(DataWifiSetWifiFrequency.kHh == null) {
                DataWifiSetWifiFrequency.kHh = new DataWifiSetWifiFrequency();
            }
            dataWifiSetWifiFrequency0 = DataWifiSetWifiFrequency.kHh;
        }
        return dataWifiSetWifiFrequency0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataWifiSetWifiFrequency ur(boolean z) {
        this.isFromLongan = z;
        return this;
    }
}

