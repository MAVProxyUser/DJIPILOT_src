package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetAudio extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetAudio instance;
    byte isEnable;
    int src;
    byte toFirstDataRate;
    byte toSecondDataRate;
    int type;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetAudio getInstance() {
    }

    public int getSrc() {
    }

    public int getType() {
    }

    public boolean isEnable() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public boolean toFirstDataRate() {
    }

    public boolean toSecondDataRate() {
    }
}

