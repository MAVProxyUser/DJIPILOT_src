package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalSetHandleParams extends DataBase implements DJIDataSyncListener {
    int kwR;
    int kwS;
    int kwT;
    int kwU;
    int kwV;
    int kwW;
    int kwX;
    int kwY;

    public DataGimbalSetHandleParams NK(int v) {
    }

    public DataGimbalSetHandleParams NL(int v) {
        this.kwS = v;
        return this;
    }

    public DataGimbalSetHandleParams NM(int v) {
    }

    public DataGimbalSetHandleParams NN(int v) {
        this.kwU = v;
        return this;
    }

    public DataGimbalSetHandleParams NO(int v) {
    }

    public DataGimbalSetHandleParams NP(int v) {
    }

    public DataGimbalSetHandleParams NQ(int v) {
    }

    public DataGimbalSetHandleParams NR(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[8];
        this._sendData[0] = (byte)this.kwR;
        this._sendData[1] = (byte)this.kwS;
        this._sendData[2] = (byte)this.kwT;
        this._sendData[3] = (byte)this.kwU;
        this._sendData[4] = (byte)this.kwV;
        this._sendData[5] = (byte)this.kwW;
        this._sendData[6] = (byte)this.kwX;
        this._sendData[7] = (byte)this.kwY;
        this.reset();
    }

    private void reset() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

