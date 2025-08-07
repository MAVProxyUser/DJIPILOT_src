package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdFlyc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycHotPointMissionSwitch extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class HOTPOINTMISSIONSWITCH extends Enum {
        private static final HOTPOINTMISSIONSWITCH[] $VALUES;
        public static final enum HOTPOINTMISSIONSWITCH PAUSE;
        public static final enum HOTPOINTMISSIONSWITCH RESUME;
        private int data;

        static {
        }

        private HOTPOINTMISSIONSWITCH(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static HOTPOINTMISSIONSWITCH find(int v) {
        }

        public int value() {
        }

        public static HOTPOINTMISSIONSWITCH valueOf(String s) {
        }

        public static HOTPOINTMISSIONSWITCH[] values() {
        }
    }

    private static DataFlycHotPointMissionSwitch instance;
    private HOTPOINTMISSIONSWITCH missionSwitch;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycHotPointMissionSwitch getInstance() {
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public void printResult() {
    }

    public DataFlycHotPointMissionSwitch setSwitch(HOTPOINTMISSIONSWITCH dataFlycHotPointMissionSwitch$HOTPOINTMISSIONSWITCH0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.FLYC.value();
        sendPack0.cmdId = CmdIdType.HotPointMissionSwitch.value();
        super.start(sendPack0, dJIDataCallBack0);
    }
}

