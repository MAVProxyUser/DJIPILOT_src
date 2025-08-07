package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiSwitchSDR extends DataBase implements DJIDataSyncListener {
    private static DataWifiSwitchSDR kHi;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiSwitchSDR getInstance() {
        DataWifiSwitchSDR dataWifiSwitchSDR0;
        Class class0 = DataWifiSwitchSDR.class;
        synchronized(class0) {
            if(DataWifiSwitchSDR.kHi == null) {
                DataWifiSwitchSDR.kHi = new DataWifiSwitchSDR();
            }
            dataWifiSwitchSDR0 = DataWifiSwitchSDR.kHi;
        }
        return dataWifiSwitchSDR0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

