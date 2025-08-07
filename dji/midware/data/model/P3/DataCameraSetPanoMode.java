package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetPanoMode extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetPanoMode klV;
    private int mode;

    static {
    }

    public DataCameraSetPanoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoMode dataCameraGetPushShotParams$PanoMode0) {
        this.mode = dataCameraGetPushShotParams$PanoMode0.value();
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetPanoMode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

