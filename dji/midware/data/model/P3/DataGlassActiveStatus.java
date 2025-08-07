package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCommon.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;

public class DataGlassActiveStatus extends DataAbstractGetPushActiveStatus {
    private static DataGlassActiveStatus kxg;

    static {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void doPack() {
    }

    public static DataGlassActiveStatus getInstance() {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public String getSN() {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void setPushRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.GLASS.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.COMMON.value();
        sendPack0.cmdId = CmdIdType.ActiveStatus.value();
        sendPack0.iYL = 5000;
        sendPack0.repeatTimes = 2;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

