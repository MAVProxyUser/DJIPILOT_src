package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiSetModeChannel extends DataBase implements DJIDataSyncListener {
    private static DataWifiSetModeChannel kGP;
    private int kGQ;
    private int kGR;

    public DataWifiSetModeChannel Qk(int v) {
    }

    public DataWifiSetModeChannel Ql(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiSetModeChannel getInstance() {
        DataWifiSetModeChannel dataWifiSetModeChannel0;
        Class class0 = DataWifiSetModeChannel.class;
        synchronized(class0) {
            if(DataWifiSetModeChannel.kGP == null) {
                DataWifiSetModeChannel.kGP = new DataWifiSetModeChannel();
            }
            dataWifiSetModeChannel0 = DataWifiSetModeChannel.kGP;
        }
        return dataWifiSetModeChannel0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

