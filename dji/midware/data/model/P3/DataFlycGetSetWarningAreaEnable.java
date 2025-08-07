package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdFlyc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycGetSetWarningAreaEnable extends DataBase implements DJIDataSyncListener {
    private static DataFlycGetSetWarningAreaEnable instance;
    private boolean isEnable;
    private boolean isToGetData;
    private int mAreaId;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public long getAckAreaId() {
    }

    public static DataFlycGetSetWarningAreaEnable getInstance() {
    }

    public boolean isAckAreaEnbale() {
    }

    public DataFlycGetSetWarningAreaEnable setAreaId(int v) {
    }

    public DataFlycGetSetWarningAreaEnable setEnable(boolean z) {
    }

    public DataFlycGetSetWarningAreaEnable setToGetData(boolean z) {
        this.isToGetData = z;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.FLYC.value();
        sendPack0.cmdId = CmdIdType.GetSetWarningAreaEnable.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

