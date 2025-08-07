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

public class DataGimbalAbsAngleControl extends DataBase implements DJIDataSyncListener {
    private boolean PitchInvalid;
    private boolean RollInvalid;
    private boolean YawInvalid;
    private boolean controlMode;
    private static DataGimbalAbsAngleControl instance;
    private int overtime;
    private short pitchAngle;
    private short rollAngle;
    private short yawAngle;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalAbsAngleControl getInstance() {
    }

    public DataGimbalAbsAngleControl setControlMode(boolean z) {
    }

    public DataGimbalAbsAngleControl setOvertime(int v) {
    }

    public DataGimbalAbsAngleControl setPitch(short v) {
    }

    public DataGimbalAbsAngleControl setPitchInvalid(boolean z) {
    }

    public DataGimbalAbsAngleControl setRoll(short v) {
    }

    public DataGimbalAbsAngleControl setRollInvalid(boolean z) {
    }

    public DataGimbalAbsAngleControl setYaw(short v) {
    }

    public DataGimbalAbsAngleControl setYawInvalid(boolean z) {
    }

    public void start() {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.GIMBAL.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.GIMBAL.value();
        sendPack0.cmdId = CmdIdType.AbsAngleControl.value();
        super.start(sendPack0);
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

