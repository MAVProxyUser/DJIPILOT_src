package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataCameraSetPhotoMode extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetPhotoMode kma;
    private int kmb;
    private int kmc;
    private int kmd;
    private int timeInterval;
    private TYPE type;

    static {
    }

    public DataCameraSetPhotoMode Kc(int v) {
    }

    public DataCameraSetPhotoMode Kd(int v) {
    }

    public DataCameraSetPhotoMode Ke(int v) {
    }

    public DataCameraSetPhotoMode Kf(int v) {
    }

    public DataCameraSetPhotoMode Kg(int v) {
    }

    public DataCameraSetPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE dataCameraSetPhoto$TYPE0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[6];
        this._sendData[0] = (byte)this.type.value();
        this._sendData[1] = (byte)this.kmb;
        this._sendData[2] = (byte)this.kmc;
        this._sendData[3] = (byte)this.kmd;
        System.arraycopy(BytesUtil.Rr(this.timeInterval), 0, this._sendData, 4, 2);
    }

    public static DataCameraSetPhotoMode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

