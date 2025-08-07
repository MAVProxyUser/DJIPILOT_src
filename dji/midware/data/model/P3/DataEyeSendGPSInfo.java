package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSendGPSInfo extends DataBase implements DJIDataSyncListener {
    private int etV;
    private static DataEyeSendGPSInfo krg;
    private double krh;
    private double kri;

    static {
    }

    public DataEyeSendGPSInfo() {
        this.krh = 0.0;
        this.kri = 0.0;
        this.etV = 0;
    }

    public DataEyeSendGPSInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeSendGPSInfo getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

