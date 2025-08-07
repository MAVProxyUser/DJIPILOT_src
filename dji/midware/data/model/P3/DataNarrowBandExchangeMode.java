package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataNarrowBandExchangeMode extends DataBase implements DJIDataSyncListener {
    private static DataNarrowBandExchangeMode kya;
    private int kyb;
    private int kyc;

    static {
    }

    public DataNarrowBandExchangeMode cA(int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[4];
        this._sendData[0] = 0;
        this._sendData[1] = (byte)this.kyb;
        this._sendData[2] = (byte)this.kyc;
        this._sendData[3] = 0;
    }

    public boolean dvt() {
    }

    public int dvu() {
    }

    public int dvv() {
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public int dvw() {
        return (int)(((Integer)this.get(3, 1, Integer.class)));
    }

    public static DataNarrowBandExchangeMode getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

