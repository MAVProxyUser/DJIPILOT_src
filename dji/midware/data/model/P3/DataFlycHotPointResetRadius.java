package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycHotPointResetRadius extends DataBase implements DJIDataSyncListener {
    private static DataFlycHotPointResetRadius ktB;
    private float radius;

    static {
    }

    public DataFlycHotPointResetRadius dg(float f) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycHotPointResetRadius getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

