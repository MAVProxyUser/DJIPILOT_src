package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdRTK.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRTKSetBaseStationScan extends DataBase implements DJIDataSyncListener {
    private boolean enabled;
    private DeviceType receiver;
    private int receiverId;

    public DataRTKSetBaseStationScan Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = this.receiver.value();
        sendPack0.receiverId = this.receiverId;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.RTK.value();
        sendPack0.cmdId = CmdIdType.SetBaseStationScanEnabled.value();
        this.start(sendPack0, dJIDataCallBack0);
    }

    public DataRTKSetBaseStationScan te(boolean z) {
        this.enabled = z;
        return this;
    }
}

