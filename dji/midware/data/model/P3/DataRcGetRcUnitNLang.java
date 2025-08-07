package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdRc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetRcUnitNLang extends DataBase implements DJIDataSyncListener {
    private static DataRcGetRcUnitNLang instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetRcUnitNLang getInstance() {
    }

    public int getLang() {
    }

    public int getUnit() {
        return ((((int)(((Integer)this.get(0, 1, Integer.class)))) & 0xC0) >> 6 & 1) == 0 ? 1 : 0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.OSD.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.RC.value();
        sendPack0.cmdId = CmdIdType.GetRcUnitNLang.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

