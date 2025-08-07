package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataADSBSetUserId extends DataBase implements DJIDataSyncListener {
    private static DataADSBSetUserId kib;
    private String kic;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataADSBSetUserId getInstance() {
        if(DataADSBSetUserId.kib == null) {
            DataADSBSetUserId.kib = new DataADSBSetUserId();
        }
        return DataADSBSetUserId.kib;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataADSBSetUserId xJ(String s) {
        this.kic = s;
        return this;
    }
}

