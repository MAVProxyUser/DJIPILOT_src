package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataPayloadSetRealUploadRate extends DataBase implements DJIDataSyncListener {
    private static DataPayloadSetRealUploadRate kAP;
    private int kAQ;
    private int receiverType;

    public DataPayloadSetRealUploadRate ON(int v) {
    }

    public DataPayloadSetRealUploadRate OO(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataPayloadSetRealUploadRate getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

