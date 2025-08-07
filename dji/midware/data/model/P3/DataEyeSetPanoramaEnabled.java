package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdEYE.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSetPanoramaEnabled extends DataBase implements DJIDataSyncListener {
    private int flag;
    private static DataEyeSetPanoramaEnabled krB;
    private int type;

    static {
    }

    public DataEyeSetPanoramaEnabled LW(int v) {
    }

    public DataEyeSetPanoramaEnabled LX(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeSetPanoramaEnabled getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.SINGLE.value();
        sendPack0.receiverId = 7;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.EYE.value();
        sendPack0.cmdId = CmdIdType.SetPanoramaEnabled.value();
        sendPack0.iYL = 3000;
        sendPack0.repeatTimes = 1;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

