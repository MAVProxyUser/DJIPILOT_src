package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdDm368.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataDm368GetParams extends DataBase implements DJIDataSyncListener {
    private DM368CmdId cmdId;
    private static DataDm368GetParams instance;
    private int mPercent;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getBandWidthPercent() {
    }

    public int getBandWidthPercentInstant() {
    }

    public int getCmdId() {
    }

    public static DataDm368GetParams getInstance() {
    }

    public int getResult() {
        if(this.cmdId == DM368CmdId.BandwidthPercentage) {
            this.mPercent = (int)(((Integer)this.get(2, 1, Integer.class)));
        }
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public DataDm368GetParams set(DM368CmdId dataDm368SetParams$DM368CmdId0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverId = 1;
        sendPack0.receiverType = DeviceType.DM368.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.DM368.value();
        sendPack0.cmdId = CmdIdType.GetParams.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

