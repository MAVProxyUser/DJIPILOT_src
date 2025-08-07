package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetMechanicalShutter extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetMechanicalShutter klH;
    private boolean mEnable;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetMechanicalShutter getInstance() {
    }

    public DataCameraSetMechanicalShutter ru(boolean z) {
        this.mEnable = z;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

