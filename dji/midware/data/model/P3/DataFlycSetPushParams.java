package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdFlyc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetPushParams extends DataBase implements DJIDataSyncListener {
    private int frequency;
    private int kim;
    private static DataFlycSetPushParams kvF;
    private ParamInfo[] kvG;
    private int size;
    private int startIndex;

    static {
    }

    public DataFlycSetPushParams Kkkkkkkkkkk(String[] arr_s) {
    }

    public DataFlycSetPushParams MM(int v) {
        this.kim = v;
        return this;
    }

    public DataFlycSetPushParams MN(int v) {
        this.frequency = v;
        return this;
    }

    public DataFlycSetPushParams MO(int v) {
        this.startIndex = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycSetPushParams getInstance() {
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
        sendPack0.cmdId = CmdIdType.SetPushParams.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

