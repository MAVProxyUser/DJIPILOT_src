package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetRawVideoFormat extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetRawVideoFormat mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFOVType() {
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public static DataCameraGetRawVideoFormat getInstance() {
    }

    public int getPlaySpeedType() {
    }

    public int getPlaySpeedValue() {
    }

    public int getRawFrameRate() {
    }

    public RawMode getRawMode() {
    }

    public int getRawResolution() {
    }

    public int getSecondVideoResolution() {
    }

    public int getSecondVideoSetting() {
    }

    public int getVideoFrameRate() {
    }

    public int getVideoResolution() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

