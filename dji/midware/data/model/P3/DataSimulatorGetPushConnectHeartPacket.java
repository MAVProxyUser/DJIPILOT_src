package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorGetPushConnectHeartPacket extends DataBase implements DJIDataSyncListener {
    private int flag;
    private static DataSimulatorGetPushConnectHeartPacket instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorGetPushConnectHeartPacket getInstance() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public DataSimulatorGetPushConnectHeartPacket setFlag(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

