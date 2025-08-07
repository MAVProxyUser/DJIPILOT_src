package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataDm368CameraVideoStreams extends DataBase implements DJIDataSyncListener {
    static class Holder {
        private static DataDm368CameraVideoStreams kpU;

        static {
        }

        static DataDm368CameraVideoStreams dsM() {
        }
    }

    private boolean kmY;
    private CameraType kpL;
    private CameraType kpM;
    private boolean kpN;
    private boolean kpO;
    private int kpP;
    private int kpQ;
    private int kpR;
    private int kpS;
    private MODE kpT;

    public DataDm368CameraVideoStreams LJ(int v) {
    }

    public DataDm368CameraVideoStreams LK(int v) {
    }

    public DataDm368CameraVideoStreams LL(int v) {
    }

    public DataDm368CameraVideoStreams LM(int v) {
    }

    public DataDm368CameraVideoStreams Www(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public DataDm368CameraVideoStreams Wwww(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public DataDm368CameraVideoStreams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataRcSetMaster$MODE0) {
        this.kpT = dataRcSetMaster$MODE0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[5];
        int v = 0;
        this._sendData[0] = (byte)(this.kpN | this.kpO << 1 | (this.kmY ^ 1) << 2 | (this.kpT == MODE.Slave ? 1 : 0) << 3);
        this._sendData[1] = (byte)(this.kpL == null ? 0 : this.kpL.value());
        byte[] arr_b = this._sendData;
        CameraType dataCameraGetPushStateInfo$CameraType0 = this.kpM;
        if(dataCameraGetPushStateInfo$CameraType0 != null) {
            v = dataCameraGetPushStateInfo$CameraType0.value();
        }
        arr_b[2] = (byte)v;
        this._sendData[3] = (byte)(this.kpP | this.kpR << 3);
        this._sendData[4] = (byte)(this.kpQ | this.kpS << 3);
    }

    public CameraType dsG() {
        return this.kpL;
    }

    public CameraType dsH() {
    }

    public int dsI() {
    }

    public int dsJ() {
        return this.kpQ;
    }

    public boolean dsK() {
    }

    public boolean dsL() {
    }

    public CameraVideoStreamInfo getBackUpCameraVideoStream() {
    }

    public CameraVideoStreamInfo getFpvCameraVideoStream() {
    }

    public static DataDm368CameraVideoStreams getInstance() {
    }

    public CameraVideoStreamInfo getLeftGimbalCameraVideoStream() {
        return new DataCameraVideoStreamGetter(this._recData).getLeftGimbalCameraVideoStream();
    }

    public CameraVideoStreamInfo getRightGimbalCameraVideoStream() {
        return new DataCameraVideoStreamGetter(this._recData).getRightGimbalCameraVideoStream();
    }

    public DataDm368CameraVideoStreams rW(boolean z) {
    }

    public DataDm368CameraVideoStreams rX(boolean z) {
        this.kpN = z;
        return this;
    }

    public DataDm368CameraVideoStreams rY(boolean z) {
        this.kpO = z;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

