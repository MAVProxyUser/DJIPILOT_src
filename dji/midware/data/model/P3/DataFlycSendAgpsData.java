package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataFlycSendAgpsData extends DataBase implements DJIDataSyncListener {
    private static DataFlycSendAgpsData kuj;
    private byte[] kuk;
    private byte[] mData;

    static {
    }

    public void QQOO(byte[] arr_b) {
        this.mData = arr_b;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, byte b, byte b1) {
        System.arraycopy(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v), 0, this.kuk, 0, 2);
        this.kuk[2] = (byte)(b & 0x7F | b1 << 7);
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        int v = this.kuk.length + this.mData.length;
        if(this._sendData == null || this._sendData.length != v) {
            this._sendData = new byte[v];
        }
        System.arraycopy(this.kuk, 0, this._sendData, 0, this.kuk.length);
        System.arraycopy(this.mData, 0, this._sendData, this.kuk.length, this.mData.length);
    }

    public Short dun() {
        return (Short)this.get(0, 2, Short.class);
    }

    public static DataFlycSendAgpsData getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

