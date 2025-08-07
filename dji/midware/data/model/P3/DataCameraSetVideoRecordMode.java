package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetVideoRecordMode extends DataBase implements DJIDataSyncListener {
    private int aQx;
    private int knK;
    private int knL;
    private int knM;
    int knN;
    int knO;
    int knP;
    private int mDuration;
    private int mInterval;

    public DataCameraSetVideoRecordMode Illlllllllllllllllll(int v, int v1, int v2) {
    }

    public DataCameraSetVideoRecordMode KL(int v) {
    }

    public DataCameraSetVideoRecordMode KM(int v) {
        this.knL = v;
        return this;
    }

    public DataCameraSetVideoRecordMode KN(int v) {
    }

    public DataCameraSetVideoRecordMode KO(int v) {
    }

    public DataCameraSetVideoRecordMode KP(int v) {
    }

    public DataCameraSetVideoRecordMode KQ(int v) {
    }

    public DataCameraSetVideoRecordMode KR(int v) {
    }

    public DataCameraSetVideoRecordMode KS(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        this.start(dJIDataCallBack0, 200, 3);
    }

    public void start(DJIDataCallBack dJIDataCallBack0, int v, int v1) {
    }
}

