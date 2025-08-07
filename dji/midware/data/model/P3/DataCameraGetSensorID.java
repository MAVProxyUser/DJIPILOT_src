package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetSensorID extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetSensorID instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[4];
        for(int v = 0; v < this._sendData.length; ++v) {
            this._sendData[v] = 0;
        }
    }

    public static DataCameraGetSensorID getInstance() {
    }

    protected String getRevertSn(int v, int v1) {
    }

    public String getSensorId() {
    }

    public int getSensorType() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

