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

public class DataSpecialLockRcControl1860 extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ButtonType extends Enum {
        public static final enum ButtonType RECORD;
        public static final enum ButtonType SHUTTER;
        private static final ButtonType[] kFO;

        static {
        }

        private ButtonType(String s, int v) {
            super(s, v);
        }

        public static ButtonType valueOf(String s) {
        }

        public static ButtonType[] values() {
        }
    }

    private boolean isEnabled;
    private boolean kFK;
    private boolean kFL;
    private static DataSpecialLockRcControl1860 kFN;

    static {
    }

    public DataSpecialLockRcControl1860 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonType dataSpecialLockRcControl1860$ButtonType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[2];
        int v = this.kFL ? 1 : 0;
        if(this.kFK) {
            v |= 2;
        }
        this._sendData[0] = (byte)v;
        this._sendData[1] = (byte)this.isEnabled;
    }

    public static DataSpecialLockRcControl1860 getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.OSD.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.SPECIAL.value();
        sendPack0.cmdId = CmdIdType.LockRcControl.value();
        sendPack0.repeatTimes = 2;
        sendPack0.iYL = 2000;
        this.start(sendPack0, dJIDataCallBack0);
    }

    public DataSpecialLockRcControl1860 uf(boolean z) {
    }
}

