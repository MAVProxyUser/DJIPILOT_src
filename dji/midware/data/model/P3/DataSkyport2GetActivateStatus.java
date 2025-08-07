package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSkyport2GetActivateStatus extends DJICommonDataBase implements DJIDataSyncListener {
    private static final int GET_ACTIVE_STATUS;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDay() {
        return (int)(((Integer)this.get(14, 1, Integer.class)));
    }

    public int getHour() {
    }

    public int getMinute() {
    }

    public int getMonth() {
        return (int)(((Integer)this.get(13, 1, Integer.class)));
    }

    public int getSecond() {
        return (int)(((Integer)this.get(17, 1, Integer.class)));
    }

    public int getYear() {
    }

    public boolean isActivated() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

