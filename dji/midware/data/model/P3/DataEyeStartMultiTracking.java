package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataEyeStartMultiTracking extends DataBase implements DJIDataSyncListener {
    private static DataEyeStartMultiTracking ksw;
    private int ksx;
    private TrackingMode ksy;
    private ArrayList ksz;

    static {
    }

    public DataEyeStartMultiTracking Mi(int v) {
        this.ksx = v;
        return this;
    }

    public DataEyeStartMultiTracking Wwwwww(ArrayList arrayList0) {
    }

    public DataEyeStartMultiTracking Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMode dataSingleVisualParam$TrackingMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        ArrayList arrayList0 = this.ksz;
        if(arrayList0 == null) {
            this._sendData = new byte[1];
        }
        else {
            this._sendData = new byte[arrayList0.size() + 2];
            this._sendData[0] = (byte)this.ksy.value();
            this._sendData[1] = (byte)this.ksx;
            for(int v = 0; v < this.ksz.size(); ++v) {
                byte[] arr_b = this._sendData;
                arr_b[v + 2] = (byte)(((int)(((Integer)this.ksz.get(v)))));
            }
        }
    }

    public static DataEyeStartMultiTracking getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

