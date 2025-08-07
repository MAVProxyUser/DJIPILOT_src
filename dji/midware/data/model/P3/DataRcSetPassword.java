package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataRcSetPassword extends DataBase implements DJIDataSyncListener {
    private static DataRcSetPassword kDt;
    private int kDu;

    static {
    }

    public DataRcSetPassword Pq(int v) {
        this.kDu = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[2];
        System.arraycopy(BytesUtil.Rr(this.kDu), 0, this._sendData, 0, 2);
    }

    public static DataRcSetPassword getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

