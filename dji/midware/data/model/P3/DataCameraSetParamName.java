package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetParamName extends DataBase implements DJIDataSyncListener {
    public static final int MAX_NAME_LENGTH;
    private static DataCameraSetParamName klW;
    private byte[] klX;
    private USER mParamIndex;

    static {
    }

    public DataCameraSetParamName(boolean z) {
    }

    public DataCameraSetParamName OO0(byte[] arr_b) {
        this.klX = arr_b;
        return this;
    }

    public DataCameraSetParamName Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(USER dataCameraSaveParams$USER0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetParamName getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

