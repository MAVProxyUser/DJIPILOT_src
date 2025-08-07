package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdGimbal.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalAngleControl extends DataBase implements DJIDataSyncListener {
    private static DataGimbalAngleControl kwn;
    private short kwo;
    private boolean kwp;
    private boolean kwq;
    private boolean kwr;
    private boolean kws;
    private boolean kwt;
    private boolean kwu;
    private int overtime;
    private short pitchAngle;
    private short rollAngle;
    private short yawAngle;

    static {
    }

    public DataGimbalAngleControl MV(int v) {
    }

    public DataGimbalAngleControl Wwwwwwwwww(short v) {
    }

    public DataGimbalAngleControl Wwwwwwwwwww(short v) {
        this.rollAngle = v;
        return this;
    }

    public DataGimbalAngleControl Wwwwwwwwwwww(short v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalAngleControl getInstance() {
    }

    public DataGimbalAngleControl sA(boolean z) {
    }

    public void start() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.GIMBAL.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.GIMBAL.value();
        sendPack0.cmdId = CmdIdType.AngleControl.value();
        super.start(sendPack0, dJIDataCallBack0);
    }

    public DataGimbalAngleControl sv(boolean z) {
    }

    public DataGimbalAngleControl sw(boolean z) {
    }

    public DataGimbalAngleControl sx(boolean z) {
    }

    public DataGimbalAngleControl sy(boolean z) {
        this.kws = z;
        return this;
    }

    public DataGimbalAngleControl sz(boolean z) {
    }
}

