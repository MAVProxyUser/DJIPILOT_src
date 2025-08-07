package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase.DATA_TYPE;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetMeteringArea extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetMeteringArea instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public DATA_TYPE getDataType() {
    }

    public int getHnum() {
    }

    public int getIndex() {
    }

    public static DataCameraGetMeteringArea getInstance() {
    }

    public int getVnum() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

