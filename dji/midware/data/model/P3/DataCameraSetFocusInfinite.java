package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetFocusInfinite extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetFocusInfinite kkU;
    private boolean kkV;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.kkV;
    }

    public static DataCameraSetFocusInfinite getInstance() {
    }

    public DataCameraSetFocusInfinite re(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

