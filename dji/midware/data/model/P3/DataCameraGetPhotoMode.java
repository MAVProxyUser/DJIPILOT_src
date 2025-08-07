package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetPhotoMode extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetPhotoMode instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getContinueNum() {
    }

    public static DataCameraGetPhotoMode getInstance() {
    }

    public int getTimeInterval() {
    }

    public int getTimeNum() {
    }

    public int getTimeType() {
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public TYPE getType() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

