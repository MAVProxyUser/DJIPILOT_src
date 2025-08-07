package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdSimulator.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorSetGetGravity extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorSetGetGravity instance;
    private int mFlag;
    private float mGravity;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorSetGetGravity getInstance() {
        DataSimulatorSetGetGravity dataSimulatorSetGetGravity0;
        Class class0 = DataSimulatorSetGetGravity.class;
        synchronized(class0) {
            if(DataSimulatorSetGetGravity.instance == null) {
                DataSimulatorSetGetGravity.instance = new DataSimulatorSetGetGravity();
            }
            dataSimulatorSetGetGravity0 = DataSimulatorSetGetGravity.instance;
        }
        return dataSimulatorSetGetGravity0;
    }

    public DataSimulatorSetGetGravity setAckFlag(boolean z) {
    }

    public DataSimulatorSetGetGravity setGravity(float f) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.SIMULATOR.value();
        sendPack0.cmdId = CmdIdType.SetGetGravity.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

