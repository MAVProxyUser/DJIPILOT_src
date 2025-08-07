package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetMCTF extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetMCTF klE;
    private boolean klF;
    private int klG;

    static {
    }

    public DataCameraSetMCTF Ka(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[2];
        this._sendData[0] = this.klF;
        this._sendData[1] = (byte)this.klG;
    }

    public static DataCameraSetMCTF getInstance() {
    }

    public DataCameraSetMCTF rt(boolean z) {
        this.klF = z;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

