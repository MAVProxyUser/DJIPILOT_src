package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetTrackingParms extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetTrackingParms knp;
    private boolean knq;
    private int knr;
    private int kns;

    static {
    }

    public DataCameraSetTrackingParms KC(int v) {
    }

    public DataCameraSetTrackingParms KD(int v) {
        this.kns = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[5];
        this._sendData[0] = (byte)this.knq;
        this._sendData[1] = (byte)(this.knr & 0xFF);
        this._sendData[2] = (byte)((this.knr & 0xFF00) >> 8);
        this._sendData[3] = (byte)(this.kns & 0xFF);
        this._sendData[4] = (byte)((this.kns & 0xFF00) >> 8);
    }

    public static DataCameraSetTrackingParms getInstance() {
    }

    public DataCameraSetTrackingParms rB(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

