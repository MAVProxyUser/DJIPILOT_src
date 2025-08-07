package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcMasterSlaveId extends DataBase implements DJIDataSyncListener {
    private static DataRcMasterSlaveId kCp;
    private String kCq;
    private boolean koq;

    static {
    }

    public DataRcMasterSlaveId() {
        this.koq = true;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String dwE() {
    }

    public static DataRcMasterSlaveId getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public void th(boolean z) {
    }

    public void yr(String s) {
    }
}

