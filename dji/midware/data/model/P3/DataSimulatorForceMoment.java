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

public class DataSimulatorForceMoment extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorForceMoment kEl;
    private int kEm;
    private int kEn;
    private int kEo;
    private int kEp;
    private int kEq;
    private int kEr;

    public DataSimulatorForceMoment PB(int v) {
    }

    public DataSimulatorForceMoment PC(int v) {
    }

    public DataSimulatorForceMoment PD(int v) {
    }

    public DataSimulatorForceMoment PE(int v) {
    }

    public DataSimulatorForceMoment PF(int v) {
        this.kEq = v;
        return this;
    }

    public DataSimulatorForceMoment PG(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorForceMoment getInstance() {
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
        sendPack0.cmdId = CmdIdType.ForceMoment.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

