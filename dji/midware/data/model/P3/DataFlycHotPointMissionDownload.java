package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycHotPointMissionDownload extends DataBase implements DJIDataSyncListener {
    private static DataFlycHotPointMissionDownload instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getHotPointAngleSpeed() {
        return (float)(((Float)this.get(34, 4, Float.class)));
    }

    public double getHotPointAttitude() {
        return (double)(((Double)this.get(18, 8, Double.class)));
    }

    public CAMERA_DIR getHotPointCameraDir() {
    }

    public ROTATION_DIR getHotPointClockWise() {
    }

    public double getHotPointLatitude() {
    }

    public double getHotPointLongitude() {
    }

    public double getHotPointRadius() {
    }

    public TO_START_POINT_MODE getHotPointToStartPointMode() {
    }

    public static DataFlycHotPointMissionDownload getInstance() {
    }

    public int getResult() {
    }

    public int getVersion() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

