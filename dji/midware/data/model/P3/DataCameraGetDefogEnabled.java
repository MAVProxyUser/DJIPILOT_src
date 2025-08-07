package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetDefogEnabled extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetDefogEnabled instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getEnabled() {
        return ((int)(((Integer)this.get(0, 1, Integer.class)))) == 1;
    }

    public static DataCameraGetDefogEnabled getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

