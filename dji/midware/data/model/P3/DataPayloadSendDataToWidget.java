package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataPayloadSendDataToWidget extends DataBase implements DJIDataSyncListener {
    public static final int kAK;
    public static final int kAL;
    private byte[] kAM;
    public static int kAN;
    private int receiverType;

    static {
    }

    public DataPayloadSendDataToWidget OL(int v) {
        this.receiverType = v;
        return this;
    }

    public DataPayloadSendDataToWidget Ssssssss(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static void setCurrentMax(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

