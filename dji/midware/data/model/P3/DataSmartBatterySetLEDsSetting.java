package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdSmartBattery.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSmartBatterySetLEDsSetting extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Action extends Enum {
        public static final enum Action GET;
        public static final enum Action SET;
        private static final Action[] kFF;
        private int value;

        static {
        }

        private Action(String s, int v, int v1) {
        }

        public int value() {
        }

        public static Action valueOf(String s) {
        }

        public static Action[] values() {
        }
    }

    private int index;
    private boolean kFC;
    private boolean kFD;
    public Action kFE;

    public DataSmartBatterySetLEDsSetting PT(int v) {
    }

    public DataSmartBatterySetLEDsSetting Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action dataSmartBatterySetLEDsSetting$Action0) {
        this.kFE = dataSmartBatterySetLEDsSetting$Action0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean dxp() {
        return (((short)(((Short)this.get(1, 1, Short.class)))) & 2) == 2;
    }

    public boolean dxq() {
    }

    public int getIndex() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.BATTERY.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.SMARTBATTERY.value();
        sendPack0.cmdId = CmdIdType.SetLEDsSetting.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }

    public DataSmartBatterySetLEDsSetting uc(boolean z) {
    }

    public DataSmartBatterySetLEDsSetting ud(boolean z) {
    }
}

