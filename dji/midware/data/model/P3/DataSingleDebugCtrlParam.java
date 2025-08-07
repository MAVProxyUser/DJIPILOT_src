package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdEYE.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSingleDebugCtrlParam extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CtrlType extends Enum {
        public static final enum CtrlType CLEAR_OBSTACLE;
        public static final enum CtrlType DEBUG_CLEAR;
        public static final enum CtrlType DEBUG_LOAD;
        public static final enum CtrlType FIXWING_GIMBALCTRL;
        public static final enum CtrlType OTHER;
        public static final enum CtrlType TAPFLY_RESET;
        public static final enum CtrlType TRACKING_MAXIMUM_SPEED;
        private final int data;
        private static final CtrlType[] kEY;

        static {
        }

        private CtrlType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CtrlType find(int v) {
        }

        public int value() {
        }

        public static CtrlType valueOf(String s) {
        }

        public static CtrlType[] values() {
            return (CtrlType[])CtrlType.kEY.clone();
        }
    }

    private float afV;
    private static DataSingleDebugCtrlParam kEW;
    private CtrlType kEX;

    static {
    }

    public DataSingleDebugCtrlParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CtrlType dataSingleDebugCtrlParam$CtrlType0, float f) {
        this.kEX = dataSingleDebugCtrlParam$CtrlType0;
        this.afV = f;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSingleDebugCtrlParam getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.SINGLE.value();
        sendPack0.receiverId = 7;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.EYE.value();
        sendPack0.cmdId = CmdIdType.DebugCtrlParam.value();
        sendPack0.iYL = 1000;
        sendPack0.repeatTimes = 2;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

