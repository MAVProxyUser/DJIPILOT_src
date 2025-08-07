package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetWbArea extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetWbArea instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getHnum() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public int getIndex() {
    }

    public static DataCameraGetWbArea getInstance() {
    }

    public int getVnum() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

