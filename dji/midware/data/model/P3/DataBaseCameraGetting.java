package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCamera.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataBaseCameraGetting extends DataBase implements DJIDataSyncListener {
    protected String cmdId;
    protected CmdIdType cmdIdType;
    protected int value;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getValue() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public DataBaseCameraGetting setCmdId(CmdIdType cmdIdCamera$CmdIdType0) {
        this.cmdIdType = cmdIdCamera$CmdIdType0;
        return this;
    }

    public void setCmdId(String s) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.CAMERA.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.CAMERA.value();
        CmdIdType cmdIdCamera$CmdIdType0 = this.cmdIdType;
        sendPack0.cmdId = cmdIdCamera$CmdIdType0 == null ? CmdIdType.valueOf(("Get" + this.cmdId)).value() : cmdIdCamera$CmdIdType0.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

