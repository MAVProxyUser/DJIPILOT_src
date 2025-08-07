package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlightSetVFenceEnabled extends DataBase implements DJIDataSyncListener {
    private boolean ksN;
    private static DataFlightSetVFenceEnabled ksO;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        if(this.ksN) {
            this._sendData[0] = (byte)0x80;
            return;
        }
        this._sendData[0] = 0;
    }

    public int dtH() {
    }

    public static DataFlightSetVFenceEnabled getInstance() {
    }

    public DataFlightSetVFenceEnabled sj(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

