package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalGetSerialParams extends DataBase implements DJIDataSyncListener {
    private static DataGimbalGetSerialParams instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[2];
        this._sendData[0] = 0;
        this._sendData[1] = 2;
    }

    public String getGimbalSerial() {
    }

    public static DataGimbalGetSerialParams getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

