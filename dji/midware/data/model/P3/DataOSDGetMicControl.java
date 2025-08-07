package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOSDGetMicControl extends DataBase implements DJIDataSyncListener {
    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getInnerEnable() {
        return ((int)(((Integer)this.get(0, 1, Integer.class)))) & 1;
    }

    public int getOutterEnable() {
        return ((int)(((Integer)this.get(1, 1, Integer.class)))) & 1;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

