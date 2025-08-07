package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraFormatSDCard extends DataBase implements DJIDataSyncListener {
    private static DataCameraFormatSDCard kjg;
    private Storage mStorage;

    static {
    }

    public DataCameraFormatSDCard() {
        this.mStorage = Storage.SDCARD;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraFormatSDCard getInstance() {
    }

    public void setStorageLocation(Storage dataCameraSetStorageInfo$Storage0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

