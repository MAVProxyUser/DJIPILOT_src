package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.io.UnsupportedEncodingException;

public class DataModule4GSetApn extends DataBase implements DJIDataSyncListener {
    private boolean kxz;
    private String mAddress;
    private DeviceType mReceiverType;

    public DataModule4GSetApn Wwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        if(this.kxz) {
            this._sendData = new byte[1];
            this._sendData[0] = 0;
            return;
        }
        try {
            byte[] arr_b = this.mAddress == null ? new byte[0] : this.mAddress.getBytes("UTF-8");
            this._sendData = new byte[arr_b.length + 2];
            this._sendData[0] = 1;
            System.arraycopy(arr_b, 0, this._sendData, 1, arr_b.length);
            this._sendData[this._sendData.length - 1] = 0;
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            unsupportedEncodingException0.printStackTrace();
        }
    }

    public DataModule4GSetApn sD(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataModule4GSetApn yf(String s) {
        this.mAddress = s;
        return this;
    }
}

