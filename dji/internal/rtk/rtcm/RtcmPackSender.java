package dji.internal.rtk.rtcm;

import dji.midware.data.config.P3.CmdIdOsd.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class RtcmPackSender extends DataBase implements DJIDataSyncListener {
    private byte[] data;

    public RtcmPackSender O0000(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    protected byte[] getData() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.OSD.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.OSD.value();
        sendPack0.cmdId = CmdIdType.SendRtcmPack.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

