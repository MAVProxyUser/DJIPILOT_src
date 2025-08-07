package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSetPOIStartWithGPS extends DataBase implements DJIDataSyncListener {
    private float afU;
    private float dyv;
    private static DataEyeSetPOIStartWithGPS krA;
    private double mLatitude;
    private double mLongitude;
    private float vf;

    static {
    }

    public DataEyeSetPOIStartWithGPS Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, float f2, float f3, float f4) {
        this.mLatitude = f;
        this.mLongitude = f1;
        this.vf = f2;
        this.dyv = f3;
        this.afU = f4;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeSetPOIStartWithGPS getInstance() {
        DataEyeSetPOIStartWithGPS dataEyeSetPOIStartWithGPS0;
        Class class0 = DataEyeSetPOIStartWithGPS.class;
        synchronized(class0) {
            if(DataEyeSetPOIStartWithGPS.krA == null) {
                DataEyeSetPOIStartWithGPS.krA = new DataEyeSetPOIStartWithGPS();
            }
            dataEyeSetPOIStartWithGPS0 = DataEyeSetPOIStartWithGPS.krA;
        }
        return dataEyeSetPOIStartWithGPS0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

