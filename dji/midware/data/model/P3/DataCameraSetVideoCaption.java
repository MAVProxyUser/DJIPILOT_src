package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetVideoCaption extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetVideoCaption knB;
    private byte mValue;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataCameraSetVideoCaption dqP() {
    }

    public static DataCameraSetVideoCaption getInstance() {
    }

    public DataCameraSetVideoCaption rD(boolean z) {
        if(z) {
            this.mValue = (byte)(this.mValue | 0x80);
            return this;
        }
        this.mValue = (byte)(this.mValue & 0xFFFFFF7F);
        return this;
    }

    public void rE(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

