package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataModule4GVideoCamera extends DataBase implements DJIDataSyncListener {
    static class Holder {
        private static DataModule4GVideoCamera kxC;

        static {
        }

        static DataModule4GVideoCamera duY() {
        }
    }

    private int ccv;
    private boolean isOpen;
    private CameraType kgc;
    private int kxA;
    private int kxB;

    public DataModule4GVideoCamera Kkkkkkkkkkkkkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public DataModule4GVideoCamera NY(int v) {
    }

    public DataModule4GVideoCamera NZ(int v) {
    }

    public DataModule4GVideoCamera Oa(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dqn() {
    }

    public CameraVideoStreamInfo getBackUpCameraVideoStream() {
        return new DataCameraVideoStreamGetter(this._recData).getBackUpCameraVideoStream();
    }

    public CameraType getCameraType() {
        return this.kgc;
    }

    public CameraVideoStreamInfo getFpvCameraVideoStream() {
    }

    public static DataModule4GVideoCamera getInstance() {
    }

    public CameraVideoStreamInfo getLeftGimbalCameraVideoStream() {
    }

    public CameraVideoStreamInfo getRightGimbalCameraVideoStream() {
        return new DataCameraVideoStreamGetter(this._recData).getRightGimbalCameraVideoStream();
    }

    public boolean isOpen() {
    }

    public DataModule4GVideoCamera sE(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

