package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdSmartBattery extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType Authentication;
        public static final enum CmdIdType DataRecordControl;
        public static final enum CmdIdType ForceShutDown;
        public static final enum CmdIdType GetBarCode;
        public static final enum CmdIdType GetHistory;
        public static final enum CmdIdType GetMultBatteryInfo;
        public static final enum CmdIdType GetPair;
        public static final enum CmdIdType GetPushBatteryInformation;
        public static final enum CmdIdType GetPushCellVoltage;
        public static final enum CmdIdType GetPushDynamicData;
        public static final enum CmdIdType GetPushReArrangement;
        public static final enum CmdIdType GetSetSelfDischargeDays;
        public static final enum CmdIdType GetStaticData;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType ParamCollect;
        public static final enum CmdIdType SelfHeatingControl;
        public static final enum CmdIdType SetLEDsSetting;
        public static final enum CmdIdType SetPair;
        public static final enum CmdIdType ShutDown;
        public static final enum CmdIdType StartUp;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private boolean isNeedCcode;
        private static CmdIdType[] kdO;
        private static final CmdIdType[] kdP;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
            super(s, v);
            this.isBlock = true;
            this.isMix = false;
            this.isNeedCcode = false;
            this.data = v1;
        }

        private CmdIdType(String s, int v, int v1, boolean z) {
            super(s, v);
            this.isBlock = true;
            this.isMix = false;
            this.isNeedCcode = false;
            this.data = v1;
            this.isNeedCcode = z;
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
            return this.cls;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
        }

        public static CmdIdType valueOf(String s) {
            return (CmdIdType)Enum.valueOf(CmdIdType.class, s);
        }

        public static CmdIdType[] values() {
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
        return CmdIdType.values();
    }
}

