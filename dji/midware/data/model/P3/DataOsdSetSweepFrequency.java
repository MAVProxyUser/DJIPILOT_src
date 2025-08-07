package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdSetSweepFrequency extends DataBase implements DJIDataSyncListener {
    private int kAr;
    private static DataOsdSetSweepFrequency kAw;
    private int kAx;
    private int receiverType;

    static {
    }

    public DataOsdSetSweepFrequency OI(int v) {
    }

    public DataOsdSetSweepFrequency OJ(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdSetSweepFrequency getInstance() {
        DataOsdSetSweepFrequency dataOsdSetSweepFrequency0;
        Class class0 = DataOsdSetSweepFrequency.class;
        synchronized(class0) {
            if(DataOsdSetSweepFrequency.kAw == null) {
                DataOsdSetSweepFrequency.kAw = new DataOsdSetSweepFrequency();
            }
            dataOsdSetSweepFrequency0 = DataOsdSetSweepFrequency.kAw;
        }
        return dataOsdSetSweepFrequency0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataOsdSetSweepFrequency ta(boolean z) {
    }

    public DataOsdSetSweepFrequency tb(boolean z) {
    }
}

