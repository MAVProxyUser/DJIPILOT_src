package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataDm368SetForesightShowed extends DataBase implements DJIDataSyncListener {
    private static DataDm368SetForesightShowed kqp;
    private int kqq;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.kqq;
    }

    public static DataDm368SetForesightShowed getInstance() {
    }

    public DataDm368SetForesightShowed sb(boolean z) {
        if(z) {
            this.kqq = 1;
            return this;
        }
        this.kqq = 0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

