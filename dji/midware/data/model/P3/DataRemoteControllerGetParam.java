package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdRc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRemoteControllerGetParam extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamType extends Enum {
        private static final ParamType[] $VALUES;
        public static final enum ParamType COUNTRY_CODE;
        public static final enum ParamType FREQUENCY_BAND_2POINT4G_RANGE;
        public static final enum ParamType FREQUENCY_BAND_5POINT7G_RANGE;
        public static final enum ParamType FREQUENCY_BAND_5POINT8G_RANGE;
        public static final enum ParamType GPS;
        public static final enum ParamType SUPPORTED_FREQUENCY_BAND;
        public static final enum ParamType UNKNOWN;
        private final int value;

        static {
        }

        private ParamType(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public boolean _equals(int v) {
        }

        static int access$000(ParamType dataRemoteControllerGetParam$ParamType0) {
        }

        public static ParamType find(int v) {
        }

        public int value() {
        }

        public static ParamType valueOf(String s) {
        }

        public static ParamType[] values() {
            return (ParamType[])ParamType.$VALUES.clone();
        }
    }

    private static DataRemoteControllerGetParam instance;
    private int type;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int[] getChannelRange() {
    }

    public int getCountryCode() {
    }

    public static DataRemoteControllerGetParam getInstance() {
    }

    public ParamType getParamType() {
    }

    public boolean is2point4GSupported() {
        return (((int)(((Integer)this.get(1, 4, Integer.class)))) & 1) == 1;
    }

    public boolean is5point7GSupported() {
    }

    public boolean is5point8GSupported() {
    }

    public DataRemoteControllerGetParam setType(ParamType dataRemoteControllerGetParam$ParamType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.OSD.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.RC.value();
        sendPack0.cmdId = CmdIdType.GetRCParam.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

