package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRTKSnrSetEnable extends DataBase implements DJIDataSyncListener {
    private boolean mEnable;
    private int mReceiverType;

    public DataRTKSnrSetEnable Pc(int v) {
        this.mReceiverType = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataRTKSnrSetEnable tf(boolean z) {
    }
}

