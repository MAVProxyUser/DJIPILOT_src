package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;

public class DataCameraGetPushTrackingStatus extends DJICameraDataBase {
    private static DataCameraGetPushTrackingStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetPushTrackingStatus getInstance() {
    }

    public boolean getStatus() {
    }

    public int getXCoord() {
        return (int)(((Integer)this.get(1, 2, Integer.class)));
    }

    public int getYCoord() {
    }
}

