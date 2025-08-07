package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycHotPointResetCamera extends DataBase implements DJIDataSyncListener {
    private static DataFlycHotPointResetCamera ktA;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycHotPointResetCamera getInstance() {
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

