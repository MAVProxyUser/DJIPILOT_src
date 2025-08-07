package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetAEBParms extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetAEBParms kjD;
    private int kjE;
    private int kjF;

    static {
    }

    public DataCameraSetAEBParms Jv(int v) {
    }

    public DataCameraSetAEBParms Jw(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[2];
        this._sendData[0] = (byte)this.kjF;
        this._sendData[1] = (byte)this.kjE;
    }

    public static DataCameraSetAEBParms getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

