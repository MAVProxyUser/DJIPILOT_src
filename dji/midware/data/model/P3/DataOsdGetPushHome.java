package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushHome extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class HeightLimitStatus extends Enum {
        private static final HeightLimitStatus[] $VALUES;
        public static final enum HeightLimitStatus AVOID_GROUND;
        public static final enum HeightLimitStatus NON_GPS;
        public static final enum HeightLimitStatus NON_LIMIT;
        public static final enum HeightLimitStatus NORMAL_LIMIT;
        public static final enum HeightLimitStatus ORIENTATION_GO;
        public static final enum HeightLimitStatus ORIENTATION_NEED_CALI;
        private int _value;
        private static volatile HeightLimitStatus[] sValues;

        static {
        }

        private HeightLimitStatus(String s, int v, int v1) {
            super(s, v);
            this._value = 0;
            this._value = v1;
        }

        private boolean _equals(int v) {
        }

        public static HeightLimitStatus find(int v) {
            if(HeightLimitStatus.sValues == null) {
                HeightLimitStatus.sValues = HeightLimitStatus.values();
            }
            HeightLimitStatus[] arr_dataOsdGetPushHome$HeightLimitStatus = HeightLimitStatus.sValues;
            for(int v1 = 0; v1 < arr_dataOsdGetPushHome$HeightLimitStatus.length; ++v1) {
                HeightLimitStatus dataOsdGetPushHome$HeightLimitStatus0 = arr_dataOsdGetPushHome$HeightLimitStatus[v1];
                if(dataOsdGetPushHome$HeightLimitStatus0._equals(v)) {
                    return dataOsdGetPushHome$HeightLimitStatus0;
                }
            }
            return HeightLimitStatus.NON_LIMIT;
        }

        public int value() {
        }

        public static HeightLimitStatus valueOf(String s) {
        }

        public static HeightLimitStatus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MotorEscmState extends Enum {
        private static final MotorEscmState[] $VALUES;
        public static final enum MotorEscmState BLOCK;
        public static final enum MotorEscmState DISCONNECT;
        public static final enum MotorEscmState ESCM_ERROR;
        public static final enum MotorEscmState MOTOR_IDLE;
        public static final enum MotorEscmState MOTOR_OFF;
        public static final enum MotorEscmState MOTOR_UP;
        public static final enum MotorEscmState NON_BALANCE;
        public static final enum MotorEscmState NON_CONNECT;
        public static final enum MotorEscmState NON_SMART;
        public static final enum MotorEscmState OTHER;
        public static final enum MotorEscmState PROPELLER_OFF;
        public static final enum MotorEscmState RESISTANCE_ERROR;
        public static final enum MotorEscmState SIGNAL_ERROR;
        private int _value;
        private static volatile MotorEscmState[] sValues;

        static {
        }

        private MotorEscmState(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static MotorEscmState find(int v) {
        }

        public int value() {
        }

        public static MotorEscmState valueOf(String s) {
        }

        public static MotorEscmState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PaddleState extends Enum {
        private static final PaddleState[] $VALUES;
        public static final enum PaddleState FLATLAND_ON_HIGHLAND;
        public static final enum PaddleState HIGHLAND_ON_FLATLAND;
        public static final enum PaddleState NORMAL;
        public static final enum PaddleState OTHER;
        private int _value;
        private static volatile PaddleState[] sValues;

        static {
        }

        private PaddleState(String s, int v, int v1) {
            super(s, v);
            this._value = 0;
            this._value = v1;
        }

        private boolean _equal(int v) {
            return this._value == v;
        }

        public static PaddleState find(int v) {
        }

        public static PaddleState valueOf(String s) {
        }

        public static PaddleState[] values() {
        }
    }

    public static final int COUNT_MOTOR_ESCM;
    private static DataOsdGetPushHome instance;
    private final MotorEscmState[] mMotorEscmStates;

    static {
    }

    public DataOsdGetPushHome() {
        this.mMotorEscmStates = new MotorEscmState[8];
    }

    public DataOsdGetPushHome(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAircraftHeadDirection() {
        return (((int)(((Integer)this.get(20, 2, Integer.class)))) & 4) >>> 2;
    }

    public int getCompassCeleStatus() {
    }

    public short getCourseLockAngle() {
    }

    public int getCurDataRecorderFileIndex() {
    }

    public int getDataRecorderRemainCapacity() {
    }

    public int getDataRecorderRemainTime() {
    }

    public int getDataRecorderStatus() {
    }

    public int getFlycLogIndex() {
    }

    public int getForceLandingHeight() {
        return this._recData == null || this._recData.length <= 45 ? 0x80000000 : ((int)(((Integer)this.get(45, 1, Integer.class))));
    }

    public int getGoHomeHeight() {
    }

    public int getGoHomeMode() {
    }

    public int getGoHomeStatus() {
    }

    public float getHeight() {
    }

    public HeightLimitStatus getHeightLimitStatus() {
    }

    public float getHeightLimitValue() {
        return (float)(((Float)this.get(37, 4, Float.class)));
    }

    public int getIMUNormalFlag() {
    }

    public int getIMUSwitchFlag() {
    }

    public MODE getIOCMode() {
    }

    public static DataOsdGetPushHome getInstance() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public MotorEscmState[] getMotorEscmState() {
        int v = (int)(((Integer)this.get(41, 4, Integer.class)));
        for(int v1 = 0; v1 < 8; ++v1) {
            this.mMotorEscmStates[v1] = MotorEscmState.find(v >> v1 * 4 & 15);
        }
        return this.mMotorEscmStates;
    }

    public PaddleState getPaddleState() {
    }

    public boolean hasGoHome() {
    }

    public boolean isAboveWater() {
    }

    public boolean isBeginnerMode() {
    }

    public boolean isBigGale() {
    }

    public boolean isBigGaleWarning() {
    }

    public boolean isCompassCeleing() {
    }

    public boolean isCompassInstallErr() {
    }

    public boolean isDynamicHomePiontEnable() {
    }

    public boolean isExtraLoadDetected() {
    }

    public boolean isFanCurrentInAbnormalState() {
    }

    public boolean isFlycInNavigationMode() {
    }

    public boolean isFlycInSimulationMode() {
    }

    public boolean isHomeRecord() {
    }

    public boolean isIOCEnabled() {
    }

    public boolean isMainGPSSignalSheltered() {
    }

    public boolean isMultipleModeOpen() {
    }

    public boolean isPropellerCoverConfirmRequired() {
    }

    public boolean isReatchLimitDistance() {
    }

    public boolean isReatchLimitHeight() {
    }

    public boolean isWingBroken() {
    }

    public boolean useAbsoluteHeight() {
    }
}

