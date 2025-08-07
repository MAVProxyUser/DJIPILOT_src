package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetSSDVideoFormat extends DataBase implements DJIDataSyncListener {
    private int fps;
    private static DataCameraSetSSDVideoFormat kmK;
    private int ratio;

    static {
    }

    public DataCameraSetSSDVideoFormat Kv(int v) {
    }

    public DataCameraSetSSDVideoFormat Kw(int v) {
        this.fps = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetSSDVideoFormat getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

