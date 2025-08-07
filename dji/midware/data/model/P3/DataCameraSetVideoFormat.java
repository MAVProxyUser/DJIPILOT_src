package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetVideoFormat extends DataBase implements DJIDataSyncListener {
    private int fps;
    private static DataCameraSetVideoFormat knG;
    private int knH;
    private int knI;
    private int knJ;
    private int ratio;

    static {
    }

    public DataCameraSetVideoFormat KG(int v) {
    }

    public DataCameraSetVideoFormat KH(int v) {
    }

    public DataCameraSetVideoFormat KI(int v) {
    }

    public DataCameraSetVideoFormat KJ(int v) {
        this.knI = v;
        return this;
    }

    public DataCameraSetVideoFormat KK(int v) {
        this.knJ = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataCameraSetVideoFormat dqR() {
        this.KG(DataCameraGetPushShotParams.getInstance().getVideoFormat(new int[]{this.receiverID}));
        this.KH(DataCameraGetPushShotParams.getInstance().getVideoFps(this.receiverID));
        this.KI(DataCameraGetPushShotParams.getInstance().getVideoFov(this.receiverID));
        this.KJ(DataCameraGetPushShotParams.getInstance().getVideoSecondOpen(this.receiverID));
        this.KK(DataCameraGetPushShotParams.getInstance().getVideoSecondRatio(this.receiverID));
        return this;
    }

    public static DataCameraSetVideoFormat getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

