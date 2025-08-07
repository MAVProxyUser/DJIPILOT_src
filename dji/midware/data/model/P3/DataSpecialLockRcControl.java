package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdSpecial.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSpecialLockRcControl extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ButtonType extends Enum {
        public static final enum ButtonType RECORD;
        public static final enum ButtonType SHUTTER;
        private static final ButtonType[] kFM;

        static {
            ButtonType.SHUTTER = new ButtonType("SHUTTER", 0);
            ButtonType.RECORD = new ButtonType("RECORD", 1);
            ButtonType.kFM = new ButtonType[]{ButtonType.SHUTTER, ButtonType.RECORD};
        }

        private ButtonType(String s, int v) {
        }

        public static ButtonType valueOf(String s) {
        }

        public static ButtonType[] values() {
        }
    }

    private boolean isEnabled;
    private static DataSpecialLockRcControl kFJ;
    private boolean kFK;
    private boolean kFL;

    static {
    }

    public DataSpecialLockRcControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonType dataSpecialLockRcControl$ButtonType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSpecialLockRcControl getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.OFDM.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.SPECIAL.value();
        sendPack0.cmdId = CmdIdType.LockRcControl.value();
        sendPack0.repeatTimes = 2;
        sendPack0.iYL = 2000;
        this.start(sendPack0, dJIDataCallBack0);
    }

    public DataSpecialLockRcControl ue(boolean z) {
        this.isEnabled = z;
        return this;
    }
}

