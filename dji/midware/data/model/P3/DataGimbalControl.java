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

public class DataGimbalControl extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MODE extends Enum {
        private static final MODE[] $VALUES;
        public static final enum MODE FPV;
        public static final enum MODE OTHER;
        public static final enum MODE YawFollow;
        public static final enum MODE YawNoFollow;
        private int data;
        private static volatile MODE[] modes;

        static {
        }

        private MODE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static MODE find(int v) {
        }

        public int value() {
        }

        public static MODE valueOf(String s) {
            return (MODE)Enum.valueOf(MODE.class, s);
        }

        public static MODE[] values() {
        }
    }

    private static DataGimbalControl instance;
    private boolean isReset;
    private MODE mode;
    private int pitch;
    private int roll;
    private int yaw;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalControl getInstance() {
    }

    public DataGimbalControl reset(boolean z) {
    }

    public DataGimbalControl setMode(MODE dataGimbalControl$MODE0) {
    }

    public DataGimbalControl setPitch(int v) {
    }

    public DataGimbalControl setRoll(int v) {
    }

    public DataGimbalControl setYaw(int v) {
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
        sendPack0.cmdId = CmdIdType.Control.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

