package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetRecordFan extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetRecordFan mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getForceFanOffT() {
    }

    public int getForceFanOnT() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public static DataCameraGetRecordFan getInstance() {
    }

    public boolean isForceTurnOffFan() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

