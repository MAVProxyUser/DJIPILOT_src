package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataSingleSetFlyYaw extends DataBase implements DJIDataSyncListener {
    private short kFh;
    private short kFi;
    private short kFj;
    private short kFk;
    private short kFl;

    public DataSingleSetFlyYaw Kkkkkkkkkkkkkkkkkkkkkkkk(short v) {
    }

    public DataSingleSetFlyYaw Kkkkkkkkkkkkkkkkkkkkkkkkk(short v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[10];
        System.arraycopy(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kFh), 0, this._sendData, 0, 2);
        System.arraycopy(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kFi), 0, this._sendData, 2, 2);
        System.arraycopy(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kFj), 0, this._sendData, 4, 2);
        System.arraycopy(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kFk), 0, this._sendData, 6, 2);
        System.arraycopy(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kFl), 0, this._sendData, 8, 2);
    }

    public void start() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

