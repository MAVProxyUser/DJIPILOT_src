package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetZoomParams extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetZoomParams knT;
    private byte knU;
    private int knV;

    static {
    }

    public DataCameraSetZoomParams KW(int v) {
    }

    public DataCameraSetZoomParams KX(int v) {
    }

    public DataCameraSetZoomParams KY(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetZoomParams getInstance() {
    }

    public void start() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

