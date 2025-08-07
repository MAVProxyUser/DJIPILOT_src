package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalRelease extends DataBase implements DJIDataSyncListener {
    private static DataGimbalRelease kwI;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalRelease getInstance() {
        DataGimbalRelease dataGimbalRelease0;
        Class class0 = DataGimbalRelease.class;
        synchronized(class0) {
            if(DataGimbalRelease.kwI == null) {
                DataGimbalRelease.kwI = new DataGimbalRelease();
            }
            dataGimbalRelease0 = DataGimbalRelease.kwI;
        }
        return dataGimbalRelease0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

