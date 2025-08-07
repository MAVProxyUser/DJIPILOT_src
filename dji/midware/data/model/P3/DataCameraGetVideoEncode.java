package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetVideoEncode extends DataBase implements DJIDataSyncListener {
    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public VideoEncodeType getPrimaryEncodeType() {
        return VideoEncodeType.find(((int)(((Integer)this.get(0, 1, Integer.class)))) & 15);
    }

    public VideoEncodeType getSecondaryEncodeType() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

