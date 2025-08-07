package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSendOnlineAGPSData extends DataBase implements DJIDataSyncListener {
    public static final int SUCCESS;
    private byte[] data;
    private int index;
    public static final int kur;
    private static DataFlycSendOnlineAGPSData kus;

    static {
    }

    public DataFlycSendOnlineAGPSData MA(int v) {
        this.index = v;
        return this;
    }

    public DataFlycSendOnlineAGPSData QQO(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int duo() {
    }

    public int duq() {
    }

    public static DataFlycSendOnlineAGPSData getInstance() {
        DataFlycSendOnlineAGPSData dataFlycSendOnlineAGPSData0;
        Class class0 = DataFlycSendOnlineAGPSData.class;
        synchronized(class0) {
            if(DataFlycSendOnlineAGPSData.kus == null) {
                DataFlycSendOnlineAGPSData.kus = new DataFlycSendOnlineAGPSData();
            }
            dataFlycSendOnlineAGPSData0 = DataFlycSendOnlineAGPSData.kus;
        }
        return dataFlycSendOnlineAGPSData0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

