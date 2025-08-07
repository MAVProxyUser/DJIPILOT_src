package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetDefogEnabled extends DataBase implements DJIDataSyncListener {
    private boolean enabled;
    private static DataCameraSetDefogEnabled kke;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetDefogEnabled getInstance() {
    }

    public DataCameraSetDefogEnabled rc(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

