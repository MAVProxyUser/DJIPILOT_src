package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdFlyc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataAsync2Listener;
import dji.midware.util.BytesUtil;

public class DataFlycJoystick extends DataBase implements DJIDataAsync2Listener {
    private byte flag;
    private static DataFlycJoystick instance;
    private float pitch;
    private float roll;
    private float throttle;
    private float yaw;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[17];
        this._sendData[0] = this.flag;
        System.arraycopy(BytesUtil.O0000(this.roll), 0, this._sendData, 1, 4);
        System.arraycopy(BytesUtil.O0000(this.pitch), 0, this._sendData, 5, 4);
        System.arraycopy(BytesUtil.O0000(this.yaw), 0, this._sendData, 9, 4);
        System.arraycopy(BytesUtil.O0000(this.throttle), 0, this._sendData, 13, 4);
    }

    public byte[] getDataForRecord() {
    }

    public static DataFlycJoystick getInstance() {
    }

    public DataFlycJoystick setFlag(byte b) {
    }

    public DataFlycJoystick setPitch(float f) {
    }

    public DataFlycJoystick setRoll(float f) {
    }

    public DataFlycJoystick setThrottle(float f) {
        this.throttle = f;
        return this;
    }

    public DataFlycJoystick setYaw(float f) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.NO.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.FLYC.value();
        sendPack0.cmdId = CmdIdType.JoyStick.value();
        sendPack0.data = this.getSendData();
        super.start(sendPack0);
    }
}

