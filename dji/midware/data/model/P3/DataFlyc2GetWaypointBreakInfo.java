package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlyc2GetWaypointBreakInfo extends DataBase implements DJIDataSyncListener {
    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getAlt() {
    }

    public int getBreakIndex() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
        return ((double)(((Double)this.get(0, 8, Double.class)))) * 180.0 / 3.141593;
    }

    public long getMissionId() {
    }

    public boolean isInfoValid() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

