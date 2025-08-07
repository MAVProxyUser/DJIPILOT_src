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

public class DataFlycNavigationSwitch extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GS_COMMAND extends Enum {
        private static final GS_COMMAND[] $VALUES;
        public static final enum GS_COMMAND CLOSE_GROUND_STATION;
        public static final enum GS_COMMAND OPEN_GROUND_STATION;
        public static final enum GS_COMMAND OTHER;
        private int data;

        static {
            GS_COMMAND.OPEN_GROUND_STATION = new GS_COMMAND("OPEN_GROUND_STATION", 0, 1);
            GS_COMMAND.CLOSE_GROUND_STATION = new GS_COMMAND("CLOSE_GROUND_STATION", 1, 2);
            GS_COMMAND.OTHER = new GS_COMMAND("OTHER", 2, 100);
            GS_COMMAND.$VALUES = new GS_COMMAND[]{GS_COMMAND.OPEN_GROUND_STATION, GS_COMMAND.CLOSE_GROUND_STATION, GS_COMMAND.OTHER};
        }

        private GS_COMMAND(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static GS_COMMAND find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static GS_COMMAND valueOf(String s) {
            return (GS_COMMAND)Enum.valueOf(GS_COMMAND.class, s);
        }

        public static GS_COMMAND[] values() {
            return (GS_COMMAND[])GS_COMMAND.$VALUES.clone();
        }
    }

    private static DataFlycNavigationSwitch instance;
    private int mRetryTimes;
    private GS_COMMAND type;

    static {
    }

    public DataFlycNavigationSwitch() {
        this.mRetryTimes = 2;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycNavigationSwitch getInstance() {
        DataFlycNavigationSwitch dataFlycNavigationSwitch0;
        Class class0 = DataFlycNavigationSwitch.class;
        synchronized(class0) {
            if(DataFlycNavigationSwitch.instance == null) {
                DataFlycNavigationSwitch.instance = new DataFlycNavigationSwitch();
            }
            dataFlycNavigationSwitch0 = DataFlycNavigationSwitch.instance;
        }
        return dataFlycNavigationSwitch0;
    }

    public int getResult() {
    }

    public DataFlycNavigationSwitch setCommand(GS_COMMAND dataFlycNavigationSwitch$GS_COMMAND0) {
    }

    public DataFlycNavigationSwitch setRetryTimes(int v) {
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
        sendPack0.cmdId = CmdIdType.NavigationSwitch.value();
        sendPack0.data = this.getSendData();
        sendPack0.repeatTimes = this.mRetryTimes;
        this.mRetryTimes = 2;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

