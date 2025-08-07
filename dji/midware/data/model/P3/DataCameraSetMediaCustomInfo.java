package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetMediaCustomInfo extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetMediaCustomInfo klI;
    private byte[] klJ;

    static {
    }

    public DataCameraSetMediaCustomInfo OO00(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetMediaCustomInfo getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

