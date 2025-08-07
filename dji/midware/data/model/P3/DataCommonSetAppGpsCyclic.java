package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonSetAppGpsCyclic extends DataBase implements DJIDataSyncListener {
    private float dyv;
    private int kpn;
    private double mLatitude;
    private double mLongitude;

    public DataCommonSetAppGpsCyclic Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, double f, double f1, float f2) {
        this.kpn = v;
        this.mLatitude = f;
        this.mLongitude = f1;
        this.dyv = f2;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

