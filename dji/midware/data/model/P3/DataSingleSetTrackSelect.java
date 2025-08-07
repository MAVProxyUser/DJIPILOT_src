package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSingleSetTrackSelect extends DataBase implements DJIDataSyncListener {
    private float dyv;
    private float gUT;
    private short kER;
    private float kFa;
    private float kFb;
    private TrackingMode kFo;
    private int kFp;
    private boolean kFq;

    public DataSingleSetTrackSelect() {
        this.kFo = TrackingMode.HEADLESS_FOLLOW;
        this.kFa = 0.0f;
        this.kFb = 0.0f;
        this.gUT = 0.0f;
        this.dyv = 0.0f;
        this.kFp = 0;
        this.kER = 0;
        this.kFq = false;
    }

    public DataSingleSetTrackSelect Kkkkkkkkkkkkkkkkkkkkkk(short v) {
    }

    public DataSingleSetTrackSelect Wwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    public DataSingleSetTrackSelect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMode dataSingleVisualParam$TrackingMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataSingleSetTrackSelect tY(boolean z) {
    }
}

