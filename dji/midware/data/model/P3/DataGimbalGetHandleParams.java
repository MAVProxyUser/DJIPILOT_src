package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalGetHandleParams extends DataBase implements DJIDataSyncListener {
    private static final String TAG;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getCellphoneSensorDisable() {
        return (((int)(((Integer)this.get(7, 1, Integer.class)))) & 1) == 1;
    }

    public int getDualChannelEnable() {
    }

    public int getPanDirection() {
    }

    public int getPitchFree() {
    }

    public int getProfile() {
    }

    public boolean getRotationFocusEnable() {
    }

    public int getTiltDirection() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public boolean getZoom2SpeedEnable() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

