package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetPushGpsSnr extends DataBase implements DJIDataSyncListener {
    private static DataFlycSetPushGpsSnr kvE;
    private boolean mEnable;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycSetPushGpsSnr getInstance() {
        DataFlycSetPushGpsSnr dataFlycSetPushGpsSnr0;
        Class class0 = DataFlycSetPushGpsSnr.class;
        synchronized(class0) {
            if(DataFlycSetPushGpsSnr.kvE == null) {
                DataFlycSetPushGpsSnr.kvE = new DataFlycSetPushGpsSnr();
            }
            dataFlycSetPushGpsSnr0 = DataFlycSetPushGpsSnr.kvE;
        }
        return dataFlycSetPushGpsSnr0;
    }

    public void setEnable(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

