package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

class DataCameraGetSDCardParams extends DataBase implements DJIDataSyncListener {
    private static DataCameraGetSDCardParams instance;
    private Storage mStorage;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetSDCardParams getInstance() {
    }

    public int getRemainedShots() {
    }

    public int getRemainedTime() {
    }

    public int getSDCardFreeSize() {
    }

    public boolean getSDCardInsertState() {
    }

    public SDCardState getSDCardState() {
        return SDCardState.find(((int)(((Integer)this.get(0, 1, Integer.class)))) & 30);
    }

    public int getSDCardTotalSize() {
        return (int)(((Integer)this.get(1, 4, Integer.class)));
    }

    public void setStorageLocation(Storage dataCameraSetStorageInfo$Storage0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

