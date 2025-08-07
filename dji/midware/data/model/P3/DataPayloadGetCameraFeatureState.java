package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataPayloadGetCameraFeatureState extends DataBase implements DJIDataSyncListener {
    private int receiverType;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean isAdjustableFocalPointSupported() {
    }

    public boolean isDigitalZoomSupported() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 1) != 0;
    }

    public boolean isDownloadPaybackSupported() {
    }

    public boolean isMeteringSupported() {
    }

    public boolean isOpticalZoomSupported() {
    }

    public DataPayloadGetCameraFeatureState setReceiverType(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

