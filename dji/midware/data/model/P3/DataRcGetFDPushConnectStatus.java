package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetFDPushConnectStatus extends DataBase implements DJIDataSyncListener {
    private static DataRcGetFDPushConnectStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getControlNums() {
        return (int)(((Integer)this.get(4, 1, Integer.class)));
    }

    public int getCurTrainer() {
    }

    public static DataRcGetFDPushConnectStatus getInstance() {
    }

    public int getMainControlStatus() {
    }

    public int getMainDeviceType() {
    }

    public RcRole getRole() {
    }

    public int getSlaveControlStatus() {
    }

    public int getSlaveDeviceType() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

