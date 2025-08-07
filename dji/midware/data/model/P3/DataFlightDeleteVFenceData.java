package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlightDeleteVFenceData extends DataBase implements DJIDataSyncListener {
    private boolean ksD;
    private static DataFlightDeleteVFenceData ksE;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        if(this.ksD) {
            this._sendData[0] = (byte)0x80;
            return;
        }
        this._sendData[0] = 0;
    }

    public static DataFlightDeleteVFenceData getInstance() {
    }

    public boolean getRspResult() {
        return ((int)(((Integer)this.get(0, 1, Integer.class)))) == 0;
    }

    public DataFlightDeleteVFenceData sh(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

