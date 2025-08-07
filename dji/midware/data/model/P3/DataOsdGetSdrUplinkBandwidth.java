package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdGetSdrUplinkBandwidth extends DataBase implements DJIDataSyncListener {
    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getRemainListCnt() {
    }

    public int getTbSize() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

