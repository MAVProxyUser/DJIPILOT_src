package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraLoadParams extends DataBase implements DJIDataSyncListener {
    private static DataCameraLoadParams instance;
    private USER user;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraLoadParams getInstance() {
        DataCameraLoadParams dataCameraLoadParams0;
        Class class0 = DataCameraLoadParams.class;
        synchronized(class0) {
            if(DataCameraLoadParams.instance == null) {
                DataCameraLoadParams.instance = new DataCameraLoadParams();
            }
            dataCameraLoadParams0 = DataCameraLoadParams.instance;
        }
        return dataCameraLoadParams0;
    }

    public DataCameraLoadParams setMode(USER dataCameraSaveParams$USER0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

