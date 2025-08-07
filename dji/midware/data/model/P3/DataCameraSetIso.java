package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetIso extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetIso kly;
    private int klz;
    private int relValue;
    private int type;

    static {
    }

    public DataCameraSetIso Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE dataCameraGetIso$TYPE0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetIso getInstance() {
    }

    public DataCameraSetIso ro(boolean z) {
        this.type = ((int)z) ^ 1;
        return this;
    }

    public DataCameraSetIso rp(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

