package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdGetPushConfig extends DataBase implements DJIDataSyncListener {
    private static DataOsdGetPushConfig instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getBandWidthPercent() {
    }

    public int getChannel() {
    }

    public static DataOsdGetPushConfig getInstance() {
    }

    public boolean getIsAuto() {
    }

    public boolean getIsMaster() {
    }

    public int getMcs() {
    }

    public boolean getSingleOrDouble() {
    }

    public int getWorkingFreq() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

