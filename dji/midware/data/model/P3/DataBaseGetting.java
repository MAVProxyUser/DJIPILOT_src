package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataBaseGetting extends DataBase implements DJIDataSyncListener {
    protected int cmdId;
    protected CmdSet cmdSet;
    protected DeviceType receiver;
    protected int value;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public byte[] getData() {
    }

    public int getValue() {
    }

    public int getValue(int v, int v1) {
    }

    public DataBaseGetting setCmdId(int v) {
    }

    public DataBaseGetting setCmdSet(CmdSet cmdSet0) {
    }

    public DataBaseGetting setReceiver(DeviceType deviceType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = this.receiver.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = this.cmdSet.value();
        sendPack0.cmdId = this.cmdId;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

