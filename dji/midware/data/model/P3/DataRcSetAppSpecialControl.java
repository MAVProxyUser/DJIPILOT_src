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

public class DataRcSetAppSpecialControl extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdType extends Enum {
        public static final enum CmdType GET_AIRCRAFT_TYPE;
        public static final enum CmdType GET_RCPRO_CONFIG;
        public static final enum CmdType GET_RC_CRACK;
        public static final enum CmdType OTHER;
        public static final enum CmdType RC_PRO_RESET_TO_FACTORY;
        public static final enum CmdType RC_PRO_SYNC;
        public static final enum CmdType RC_VIBRATE;
        public static final enum CmdType SET_AIRCRAFT_TYPE;
        public static final enum CmdType SET_GIMBAL_CONTROL;
        public static final enum CmdType SET_RCPRO_CONFIG;
        public static final enum CmdType SET_RC_CRACK;
        public static final enum CmdType SHIELD_CUSTOMKEY;
        private final int data;
        private static final CmdType[] kCB;

        static {
            CmdType.SHIELD_CUSTOMKEY = new CmdType("SHIELD_CUSTOMKEY", 0, 1);
            CmdType.RC_VIBRATE = new CmdType("RC_VIBRATE", 1, 2);
            CmdType.SET_RC_CRACK = new CmdType("SET_RC_CRACK", 2, 5);
            CmdType.GET_RC_CRACK = new CmdType("GET_RC_CRACK", 3, 6);
            CmdType.SET_GIMBAL_CONTROL = new CmdType("SET_GIMBAL_CONTROL", 4, 9);
            CmdType.SET_AIRCRAFT_TYPE = new CmdType("SET_AIRCRAFT_TYPE", 5, 14);
            CmdType.GET_AIRCRAFT_TYPE = new CmdType("GET_AIRCRAFT_TYPE", 6, 15);
            CmdType.SET_RCPRO_CONFIG = new CmdType("SET_RCPRO_CONFIG", 7, 16);
            CmdType.GET_RCPRO_CONFIG = new CmdType("GET_RCPRO_CONFIG", 8, 17);
            CmdType.RC_PRO_SYNC = new CmdType("RC_PRO_SYNC", 9, 19);
            CmdType.RC_PRO_RESET_TO_FACTORY = new CmdType("RC_PRO_RESET_TO_FACTORY", 10, 35);
            CmdType.OTHER = new CmdType("OTHER", 11, 100);
            CmdType.kCB = new CmdType[]{CmdType.SHIELD_CUSTOMKEY, CmdType.RC_VIBRATE, CmdType.SET_RC_CRACK, CmdType.GET_RC_CRACK, CmdType.SET_GIMBAL_CONTROL, CmdType.SET_AIRCRAFT_TYPE, CmdType.GET_AIRCRAFT_TYPE, CmdType.SET_RCPRO_CONFIG, CmdType.GET_RCPRO_CONFIG, CmdType.RC_PRO_SYNC, CmdType.RC_PRO_RESET_TO_FACTORY, CmdType.OTHER};
        }

        private CmdType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CmdType find(int v) {
            CmdType dataRcSetAppSpecialControl$CmdType0 = CmdType.SHIELD_CUSTOMKEY;
            CmdType[] arr_dataRcSetAppSpecialControl$CmdType = CmdType.values();
            for(int v1 = 0; v1 < arr_dataRcSetAppSpecialControl$CmdType.length; ++v1) {
                CmdType dataRcSetAppSpecialControl$CmdType1 = arr_dataRcSetAppSpecialControl$CmdType[v1];
                if(dataRcSetAppSpecialControl$CmdType1._equals(v)) {
                    return dataRcSetAppSpecialControl$CmdType1;
                }
            }
            return dataRcSetAppSpecialControl$CmdType0;
        }

        public int value() {
        }

        public static CmdType valueOf(String s) {
            return (CmdType)Enum.valueOf(CmdType.class, s);
        }

        public static CmdType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RcAircraftType extends Enum {
        public static final enum RcAircraftType IN2;
        public static final enum RcAircraftType OTHER;
        public static final enum RcAircraftType P3_ADVANCED;
        public static final enum RcAircraftType P3_PROFESSIONAL;
        public static final enum RcAircraftType P4;
        public static final enum RcAircraftType P4_ADVANCED;
        public static final enum RcAircraftType P4_PROFESSIONAL;
        private final int data;
        private static final RcAircraftType[] kCC;

        static {
        }

        private RcAircraftType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static RcAircraftType find(int v) {
        }

        public int value() {
        }

        public static RcAircraftType valueOf(String s) {
            return (RcAircraftType)Enum.valueOf(RcAircraftType.class, s);
        }

        public static RcAircraftType[] values() {
        }
    }

    private CmdType kCA;
    private static DataRcSetAppSpecialControl kCz;
    private byte mValue;

    static {
    }

    public DataRcSetAppSpecialControl Wwwwwwwww(byte b) {
    }

    public DataRcSetAppSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdType dataRcSetAppSpecialControl$CmdType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public CmdType dwI() {
        return CmdType.find(((Integer)this.get(0, 1, Integer.class)).intValue());
    }

    public boolean dwJ() {
    }

    public static DataRcSetAppSpecialControl getInstance() {
    }

    public int getValue() {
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
        sendPack0.cmdId = CmdIdType.AppSpecailControl.value();
        sendPack0.data = this.getSendData();
        sendPack0.repeatTimes = 3;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

