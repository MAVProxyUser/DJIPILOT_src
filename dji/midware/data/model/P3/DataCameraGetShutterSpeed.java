package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetShutterSpeed extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetShutterSpeed instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public TYPE getAuto() {
    }

    public static DataCameraGetShutterSpeed getInstance() {
    }

    public float getValue() {
    }

    public boolean isReciprocal() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

