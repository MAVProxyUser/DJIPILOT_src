package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSetTimeLapseSubMode extends DataBase implements DJIDataSyncListener {
    private static DataEyeSetTimeLapseSubMode ksk;
    private int ksl;
    public static final int ksm;
    public static final int ksn;
    public static final int kso;
    public static final int ksp;

    static {
    }

    public DataEyeSetTimeLapseSubMode Mh(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeSetTimeLapseSubMode getInstance() {
        DataEyeSetTimeLapseSubMode dataEyeSetTimeLapseSubMode0;
        Class class0 = DataEyeSetTimeLapseSubMode.class;
        synchronized(class0) {
            if(DataEyeSetTimeLapseSubMode.ksk == null) {
                DataEyeSetTimeLapseSubMode.ksk = new DataEyeSetTimeLapseSubMode();
            }
            dataEyeSetTimeLapseSubMode0 = DataEyeSetTimeLapseSubMode.ksk;
        }
        return dataEyeSetTimeLapseSubMode0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

