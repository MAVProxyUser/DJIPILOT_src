package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdSimulator extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType CrashShutDown;
        public static final enum CmdIdType CtrlMotor;
        public static final enum CmdIdType ForceMoment;
        public static final enum CmdIdType GetFrequency;
        public static final enum CmdIdType GetPushConnectHeartPacket;
        public static final enum CmdIdType GetPushFlightStatusParams;
        public static final enum CmdIdType GetPushMainControllerReturnParams;
        public static final enum CmdIdType Momentum;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType RequestMainControllerParams;
        public static final enum CmdIdType ResetAll;
        public static final enum CmdIdType SetGetAirParams;
        public static final enum CmdIdType SetGetArea;
        public static final enum CmdIdType SetGetArmLength;
        public static final enum CmdIdType SetGetBatterySetting;
        public static final enum CmdIdType SetGetGravity;
        public static final enum CmdIdType SetGetMassInertia;
        public static final enum CmdIdType SetGetMotorSetting;
        public static final enum CmdIdType SetGetTemperature;
        public static final enum CmdIdType SetGetWind;
        public static final enum CmdIdType SimulateFlightCommend;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isNeedCcode;
        private static CmdIdType[] kdM;
        private static final CmdIdType[] kdN;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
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
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
            return this.isNeedCcode;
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
        return this.cr(v, v2);
    }

    public String cr(int v, int v1) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
        return CmdIdType.values();
    }
}

