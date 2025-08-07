package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataWifiGetPushFirstConnectedMac extends DataBase {
    private static DataWifiGetPushFirstConnectedMac mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiGetPushFirstConnectedMac getInstance() {
        DataWifiGetPushFirstConnectedMac dataWifiGetPushFirstConnectedMac0;
        Class class0 = DataWifiGetPushFirstConnectedMac.class;
        synchronized(class0) {
            if(DataWifiGetPushFirstConnectedMac.mInstance == null) {
                DataWifiGetPushFirstConnectedMac.mInstance = new DataWifiGetPushFirstConnectedMac();
            }
            dataWifiGetPushFirstConnectedMac0 = DataWifiGetPushFirstConnectedMac.mInstance;
        }
        return dataWifiGetPushFirstConnectedMac0;
    }
}

