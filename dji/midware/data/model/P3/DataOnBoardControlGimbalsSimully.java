package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdOnBoardSDK.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOnBoardControlGimbalsSimully extends DataBase implements DJIDataSyncListener {
    private boolean kyH;
    private byte kyI;
    private DeviceType kyJ;

    public DataOnBoardControlGimbalsSimully() {
        this.kyH = false;
        this.kyJ = DeviceType.GIMBAL;
    }

    public DataOnBoardControlGimbalsSimully Kkkkkkkkkkk(int v, boolean z) {
    }

    public DataOnBoardControlGimbalsSimully Wwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataOnBoardControlGimbalsSimully sO(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = (this.kyJ == null ? DeviceType.GIMBAL : this.kyJ).value();
        sendPack0.receiverId = 7;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.OnboardSDK.value();
        sendPack0.cmdId = CmdIdType.activateControlGimbalSimultanously.value();
        sendPack0.iYL = 1000;
        sendPack0.repeatTimes = 2;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

