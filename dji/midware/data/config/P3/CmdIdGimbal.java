package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdGimbal extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType AbsAngleControl;
        public static final enum CmdIdType AngleControl;
        public static final enum CmdIdType AutoCalibration;
        public static final enum CmdIdType CommonProtocol;
        public static final enum CmdIdType Control;
        public static final enum CmdIdType ControlParaCalibration;
        public static final enum CmdIdType ControlParaCalibrationStatus;
        public static final enum CmdIdType GetHandleParams;
        public static final enum CmdIdType GetPushAbnormalStatus;
        public static final enum CmdIdType GetPushAutoCalibrationStatus;
        public static final enum CmdIdType GetPushHandheldStickState;
        public static final enum CmdIdType GetPushParams;
        public static final enum CmdIdType GetPushTimelapseStatus;
        public static final enum CmdIdType GetPushTutorialStatus;
        public static final enum CmdIdType GetPushType;
        public static final enum CmdIdType GetPushUserParams;
        public static final enum CmdIdType GetSerialParams;
        public static final enum CmdIdType GetUserParams;
        public static final enum CmdIdType GimbalAdjust;
        public static final enum CmdIdType GimbalAdjustStatus;
        public static final enum CmdIdType NotifyCameraInfo;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType ResetAndSetMode;
        public static final enum CmdIdType ResetUserParams;
        public static final enum CmdIdType RobinGetParams;
        public static final enum CmdIdType RobinPushBattery;
        public static final enum CmdIdType RobinSetParams;
        public static final enum CmdIdType RollFinetune;
        public static final enum CmdIdType SaveUserParams;
        public static final enum CmdIdType SetAngle;
        public static final enum CmdIdType SetGimbalRelease;
        public static final enum CmdIdType SetHandheldStickControlEnabled;
        public static final enum CmdIdType SetHandleParams;
        public static final enum CmdIdType SetOnOrOff;
        public static final enum CmdIdType SetTimelapseParams;
        public static final enum CmdIdType SetTutorialStep;
        public static final enum CmdIdType SetUserParams;
        public static final enum CmdIdType SpeedControl;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private static CmdIdType[] kdn;
        private static final CmdIdType[] kdo;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
            super(s, v);
            this.isBlock = true;
            this.data = v1;
            this.isBlock = z;
            this.cls = class0;
            this.dataBase = DataUtil.getDataBaseInstRefl(class0);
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
            return this.isBlock;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
            return false;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
        }

        public static CmdIdType valueOf(String s) {
        }

        public static CmdIdType[] values() {
            return (CmdIdType[])CmdIdType.kdo.clone();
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
    }
}

