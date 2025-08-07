package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSendUserLocation extends DataBase implements DJIDataSyncListener {
    private double krh;
    private double kri;
    private static DataEyeSendUserLocation krj;
    private float krk;
    private float krl;
    private short krm;

    static {
    }

    public DataEyeSendUserLocation() {
        this.krh = 0.0;
        this.kri = 0.0;
        this.krk = 0.0f;
        this.krl = 0.0f;
        this.krm = 0;
    }

    public DataEyeSendUserLocation IIll(float f, float f1) {
    }

    public DataEyeSendUserLocation Illl(double f, double f1) {
    }

    public DataEyeSendUserLocation Wwwwwwwwwwwwwww(short v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeSendUserLocation getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

