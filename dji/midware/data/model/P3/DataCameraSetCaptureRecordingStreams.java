package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataCameraSetCaptureRecordingStreams extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetCaptureRecordingStreams kjV;
    private int kjW;
    private List kjX;
    private int kjY;
    private boolean requestCurrentScreen;
    private int requestType;

    static {
    }

    public DataCameraSetCaptureRecordingStreams() {
        this.requestType = 0;
        this.kjY = 0;
    }

    public DataCameraSetCaptureRecordingStreams JA(int v) {
    }

    public DataCameraSetCaptureRecordingStreams Jz(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        int v = this.kjY;
        if(v <= 0) {
            this._sendData = new byte[1];
            this._sendData[0] = (byte)this.dqF();
            return;
        }
        this._sendData = new byte[v + 1];
        this._sendData[0] = (byte)this.dqF();
        for(int v1 = 1; v1 < v + 1; ++v1) {
            byte[] arr_b = this._sendData;
            arr_b[v1] = ((Integer)this.kjX.get(v1 - 1)).byteValue();
        }
    }

    private int dqF() {
    }

    public DataCameraSetCaptureRecordingStreams fQ(List list0) {
        this.kjX = list0;
        if(list0 != null) {
            this.kjY = list0.size();
        }
        return this;
    }

    public static DataCameraSetCaptureRecordingStreams getInstance() {
    }

    public DataCameraSetCaptureRecordingStreams rb(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

