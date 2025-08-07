package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataPayloadTurnOnOffPush extends DataBase implements DJIDataSyncListener {
    private final int kAS;
    private final int kAT;
    private int kAU;
    private int receiverType;

    public DataPayloadTurnOnOffPush OT(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataPayloadTurnOnOffPush dvZ() {
    }

    public DataPayloadTurnOnOffPush dwa() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

