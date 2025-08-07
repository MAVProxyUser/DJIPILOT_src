package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetShotInfo extends DJICameraDataBase implements DJIDataSyncListener {
    private static DataCameraGetShotInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getHardVersion() {
        return (int)(((Integer)this.get(4, 2, Integer.class)));
    }

    public static DataCameraGetShotInfo getInstance() {
    }

    public int getMemberId() {
    }

    public int getModelId() {
    }

    public String getName() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

