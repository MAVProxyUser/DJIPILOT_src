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

public class DataSmartBatterySelfHeatingControl extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SelfHeatingCommand extends Enum {
        public static final enum SelfHeatingCommand OFF;
        public static final enum SelfHeatingCommand ON;
        public static final enum SelfHeatingCommand UNKNOWN;
        private int data;
        private static final SelfHeatingCommand[] kFB;

        static {
            SelfHeatingCommand.ON = new SelfHeatingCommand("ON", 0, 1);
            SelfHeatingCommand.OFF = new SelfHeatingCommand("OFF", 1, 2);
            SelfHeatingCommand.UNKNOWN = new SelfHeatingCommand("UNKNOWN", 2, 0xFF);
            SelfHeatingCommand.kFB = new SelfHeatingCommand[]{SelfHeatingCommand.ON, SelfHeatingCommand.OFF, SelfHeatingCommand.UNKNOWN};
        }

        private SelfHeatingCommand(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static SelfHeatingCommand find(int v) {
        }

        public int value() {
        }

        public static SelfHeatingCommand valueOf(String s) {
        }

        public static SelfHeatingCommand[] values() {
        }
    }

    private SelfHeatingCommand kFA;

    public DataSmartBatterySelfHeatingControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelfHeatingCommand dataSmartBatterySelfHeatingControl$SelfHeatingCommand0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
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
        sendPack0.cmdId = CmdIdType.SelfHeatingControl.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

