package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataGimbalCommonProtocol extends DataBase implements DJIDataSyncListener {
    private int kwv;
    private int kww;
    private int kwx;
    private int kwy;

    public DataGimbalCommonProtocol MW(int v) {
    }

    public DataGimbalCommonProtocol MX(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        int v = this.kwx;
        if(v == 0) {
            return;
        }
        this._sendData = new byte[v + 3];
        this._sendData[0] = (byte)this.kwv;
        this._sendData[1] = (byte)this.kww;
        this._sendData[2] = (byte)this.kwx;
        System.arraycopy(BytesUtil.getBytes(this.kwy), 0, this._sendData, 3, this.kwx);
    }

    public boolean duG() {
    }

    public DataGimbalCommonProtocol sB(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

