package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetMCTF extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetMCTF instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetMCTF getInstance() {
    }

    public int getStrength() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public boolean isEnable() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

