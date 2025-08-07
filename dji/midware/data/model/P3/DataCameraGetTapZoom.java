package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetTapZoom extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetTapZoom instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getEnabled() {
    }

    public static DataCameraGetTapZoom getInstance() {
    }

    public int getMultiplier() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

