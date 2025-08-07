package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSingleGetMainCameraBandwidthPercent extends DataBase implements DJIDataSyncListener {
    private static DataSingleGetMainCameraBandwidthPercent instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSingleGetMainCameraBandwidthPercent getInstance() {
    }

    public int getPercent() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

