package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetWhiteBalance extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetWhiteBalance knR;
    private int knS;
    protected int mRepeatTime;
    protected int mTimeOut;
    private int type;

    static {
    }

    public DataCameraSetWhiteBalance() {
        this.mTimeOut = 1000;
        this.mRepeatTime = 2;
    }

    public DataCameraSetWhiteBalance KU(int v) {
    }

    public DataCameraSetWhiteBalance KV(int v) {
    }

    public DataCameraSetWhiteBalance cx(int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataCameraSetWhiteBalance dqS() {
    }

    public static DataCameraSetWhiteBalance getInstance() {
        DataCameraSetWhiteBalance dataCameraSetWhiteBalance0;
        Class class0 = DataCameraSetWhiteBalance.class;
        synchronized(class0) {
            if(DataCameraSetWhiteBalance.knR == null) {
                DataCameraSetWhiteBalance.knR = new DataCameraSetWhiteBalance();
            }
            dataCameraSetWhiteBalance0 = DataCameraSetWhiteBalance.knR;
        }
        return dataCameraSetWhiteBalance0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

