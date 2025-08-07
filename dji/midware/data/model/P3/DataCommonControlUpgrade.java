package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCommon.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonControlUpgrade extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ControlCmd extends Enum {
        public static final enum ControlCmd Cancel;
        public static final enum ControlCmd OTHER;
        public static final enum ControlCmd Pause;
        public static final enum ControlCmd Restart;
        public static final enum ControlCmd Start;
        public static final enum ControlCmd Stop;
        public static final enum ControlCmd StopPush;
        private int data;
        private static final ControlCmd[] koN;

        static {
        }

        private ControlCmd(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ControlCmd find(int v) {
        }

        public int value() {
        }

        public static ControlCmd valueOf(String s) {
            return (ControlCmd)Enum.valueOf(ControlCmd.class, s);
        }

        public static ControlCmd[] values() {
        }
    }

    private static DataCommonControlUpgrade koL;
    private ControlCmd koM;
    private int mReceiveId;
    private DeviceType mReceiveType;

    static {
    }

    public DataCommonControlUpgrade Lq(int v) {
    }

    public DataCommonControlUpgrade Wwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    public DataCommonControlUpgrade Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlCmd dataCommonControlUpgrade$ControlCmd0) {
        this.koM = dataCommonControlUpgrade$ControlCmd0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCommonControlUpgrade getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = this.mReceiveType.value();
        sendPack0.receiverId = this.mReceiveId;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.COMMON.value();
        sendPack0.cmdId = CmdIdType.ControlUpgrade.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

