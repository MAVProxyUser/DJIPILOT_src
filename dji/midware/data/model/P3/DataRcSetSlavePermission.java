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

public class DataRcSetSlavePermission extends DataBase implements DJIDataSyncListener {
    public static class RcSlavePermission {
        public int id;
        public boolean pitch;
        public boolean playback;
        public boolean record;
        public boolean roll;
        public boolean takephoto;
        public boolean yaw;

    }

    private static DataRcSetSlavePermission kDH;
    private RcSlavePermission kDI;

    static {
    }

    public DataRcSetSlavePermission Pt(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcSetSlavePermission getInstance() {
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
        sendPack0.cmdId = CmdIdType.SetSlavePermission.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }

    public DataRcSetSlavePermission tj(boolean z) {
    }

    public DataRcSetSlavePermission tk(boolean z) {
        this.kDI.record = z;
        return this;
    }

    public DataRcSetSlavePermission tl(boolean z) {
    }

    public DataRcSetSlavePermission tm(boolean z) {
    }

    public DataRcSetSlavePermission tn(boolean z) {
    }

    public DataRcSetSlavePermission to(boolean z) {
    }

    private int tp(boolean z) {
    }
}

