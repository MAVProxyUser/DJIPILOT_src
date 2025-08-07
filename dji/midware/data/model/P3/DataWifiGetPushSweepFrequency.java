package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataWifiGetPushSweepFrequency extends DataBase {
    private static DataWifiGetPushSweepFrequency instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int[] get24GRssiList() {
    }

    public int[] get5GRssiList() {
    }

    public static DataWifiGetPushSweepFrequency getInstance() {
        DataWifiGetPushSweepFrequency dataWifiGetPushSweepFrequency0;
        Class class0 = DataWifiGetPushSweepFrequency.class;
        synchronized(class0) {
            if(DataWifiGetPushSweepFrequency.instance == null) {
                DataWifiGetPushSweepFrequency.instance = new DataWifiGetPushSweepFrequency();
            }
            dataWifiGetPushSweepFrequency0 = DataWifiGetPushSweepFrequency.instance;
        }
        return dataWifiGetPushSweepFrequency0;
    }

    public int getTotal() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

