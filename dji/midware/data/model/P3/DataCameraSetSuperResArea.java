package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataCameraSetSuperResArea extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetSuperResArea kne;
    private float knf;
    private float kng;
    private float knh;
    private float kni;

    static {
    }

    public DataCameraSetSuperResArea IIllll(float f, float f1) {
    }

    public DataCameraSetSuperResArea IIlllll(float f, float f1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[16];
        System.arraycopy(BytesUtil.O0000(this.knf), 0, this._sendData, 0, 4);
        System.arraycopy(BytesUtil.O0000(this.kng), 0, this._sendData, 4, 4);
        System.arraycopy(BytesUtil.O0000(this.knh), 0, this._sendData, 8, 4);
        System.arraycopy(BytesUtil.O0000(this.kni), 0, this._sendData, 12, 4);
    }

    public static DataCameraSetSuperResArea getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

