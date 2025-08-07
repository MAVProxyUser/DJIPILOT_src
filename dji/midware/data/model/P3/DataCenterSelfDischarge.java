package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCenterSelfDischarge extends DataBase implements DJIDataSyncListener {
    private static DataCenterSelfDischarge instance;
    private int mDay;
    private boolean mGet;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDay() {
    }

    public static DataCenterSelfDischarge getInstance() {
    }

    public DataCenterSelfDischarge setDays(int v) {
        this.mDay = v;
        return this;
    }

    public DataCenterSelfDischarge setFlag(boolean z) {
        this.mGet = z;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

