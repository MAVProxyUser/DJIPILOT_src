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
import dji.midware.util.BytesUtil;

public class DataGimbalSpeedControl extends DataBase implements DJIDataSyncListener {
    private static DataGimbalSpeedControl instance;
    private boolean isGetPermission;
    private boolean multiControl;
    private int pitch;
    private int roll;
    private int yaw;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[7];
        System.arraycopy(BytesUtil.Rr(this.yaw), 0, this._sendData, 0, 2);
        System.arraycopy(BytesUtil.Rr(this.roll), 0, this._sendData, 2, 2);
        System.arraycopy(BytesUtil.Rr(this.pitch), 0, this._sendData, 4, 2);
        this._sendData[6] = (byte)(this.isGetPermission << 7);
    }

    public static DataGimbalSpeedControl getInstance() {
    }

    public DataGimbalSpeedControl setMultiControl(boolean z) {
    }

    public DataGimbalSpeedControl setPermission(boolean z) {
    }

    public DataGimbalSpeedControl setPitch(int v) {
        this.pitch = v;
        return this;
    }

    public DataGimbalSpeedControl setRoll(int v) {
        this.roll = v;
        return this;
    }

    public DataGimbalSpeedControl setYaw(int v) {
    }

    public void start() {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.GIMBAL.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.GIMBAL.value();
        sendPack0.cmdId = CmdIdType.SpeedControl.value();
        super.start(sendPack0);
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
        sendPack0.cmdId = CmdIdType.SpeedControl.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

