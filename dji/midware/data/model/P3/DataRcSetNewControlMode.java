package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSetNewControlMode extends DataBase implements DJIDataSyncListener {
    private static DataRcSetNewControlMode kDq;
    private RcRole kDr;
    private int kDs;

    static {
    }

    public DataRcSetNewControlMode Pp(int v) {
    }

    public DataRcSetNewControlMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcRole dataRcGetRcRole$RcRole0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[2];
        this._sendData[0] = (byte)this.kDr.value();
        this._sendData[1] = (byte)this.kDs;
    }

    public static DataRcSetNewControlMode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

