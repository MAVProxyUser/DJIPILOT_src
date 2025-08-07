package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetPushChart extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetPushChart kme;
    private boolean mEnable;

    static {
    }

    public DataCameraSetPushChart() {
        this.mEnable = false;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        if(this.mEnable) {
            this._sendData[0] = 1;
            return;
        }
        this._sendData[0] = 0;
    }

    public static DataCameraSetPushChart getInstance() {
    }

    public DataCameraSetPushChart rv(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

