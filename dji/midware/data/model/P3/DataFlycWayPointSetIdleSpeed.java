package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycWayPointSetIdleSpeed extends DataBase implements DJIDataSyncListener {
    private float idleSpeed;
    private static DataFlycWayPointSetIdleSpeed kwb;

    static {
    }

    public void dj(float f) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getIdleSpeed() {
    }

    public static DataFlycWayPointSetIdleSpeed getInstance() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

