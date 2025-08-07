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

public class DataEyeFixedWingControl extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FixedWingCtrlType extends Enum {
        public static final enum FixedWingCtrlType ENTER;
        public static final enum FixedWingCtrlType EXIT;
        public static final enum FixedWingCtrlType OTHER;
        public static final enum FixedWingCtrlType READY;
        private final int data;
        private static final FixedWingCtrlType[] kqT;

        static {
        }

        private FixedWingCtrlType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FixedWingCtrlType find(int v) {
        }

        public int value() {
        }

        public static FixedWingCtrlType valueOf(String s) {
        }

        public static FixedWingCtrlType[] values() {
        }
    }

    private FixedWingCtrlType kqR;
    private static DataEyeFixedWingControl kqS;

    static {
    }

    public DataEyeFixedWingControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FixedWingCtrlType dataEyeFixedWingControl$FixedWingCtrlType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeFixedWingControl getInstance() {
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
        sendPack0.cmdId = CmdIdType.FixedWingCtrl.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

