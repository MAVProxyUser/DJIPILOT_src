package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSendGpsInfo extends DataBase implements DJIDataSyncListener {
    private static DataFlycSendGpsInfo instance;
    private double latitude;
    private double longitude;
    private short mAltitude;
    private short mHeading;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycSendGpsInfo getInstance() {
        DataFlycSendGpsInfo dataFlycSendGpsInfo0;
        Class class0 = DataFlycSendGpsInfo.class;
        synchronized(class0) {
            if(DataFlycSendGpsInfo.instance == null) {
                DataFlycSendGpsInfo.instance = new DataFlycSendGpsInfo();
            }
            dataFlycSendGpsInfo0 = DataFlycSendGpsInfo.instance;
        }
        return dataFlycSendGpsInfo0;
    }

    public int getResult() {
    }

    public DataFlycSendGpsInfo setAltitude(short v) {
    }

    public DataFlycSendGpsInfo setHeading(short v) {
    }

    public DataFlycSendGpsInfo setLatitude(double f) {
    }

    public DataFlycSendGpsInfo setLongitude(double f) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

