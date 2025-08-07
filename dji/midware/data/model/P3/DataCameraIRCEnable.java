package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraIRCEnable extends DataBase implements DJIDataSyncListener {
    private boolean enable;
    private boolean kjk;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean isEnabled() {
        return (((short)(((Short)this.get(0, 1, Short.class)))) & 1) != 0;
    }

    public DataCameraIRCEnable qV(boolean z) {
    }

    public void setEnable(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

