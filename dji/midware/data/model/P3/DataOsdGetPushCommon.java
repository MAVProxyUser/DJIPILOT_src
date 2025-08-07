package dji.midware.data.model.P3;

import dji.logic.mc.DJIMcHelper;
import dji.midware.data.model.base.DJIOsdDataBase;

public class DataOsdGetPushCommon extends DJIOsdDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BatteryType extends Enum {
        private static final BatteryType[] $VALUES;
        public static final enum BatteryType NonSmart;
        public static final enum BatteryType Smart;
        public static final enum BatteryType Unknown;
        private int _value;
        private static volatile BatteryType[] sValues;

        static {
        }

        private BatteryType(String s, int v, int v1) {
            super(s, v);
            this._value = 0;
            this._value = v1;
        }

        private boolean _equals(int v) {
        }

        public static BatteryType find(int v) {
        }

        public int value() {
        }

        public static BatteryType valueOf(String s) {
        }

        public static BatteryType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DroneType extends Enum {
        private static final DroneType[] $VALUES;
        public static final enum DroneType A2;
        public static final enum DroneType A3;
        public static final enum DroneType ACEONE;
        public static final enum DroneType Inspire;
        public static final enum DroneType M200;
        public static final enum DroneType M210;
        public static final enum DroneType M210RTK;
        public static final enum DroneType Mammoth;
        public static final enum DroneType N3;
        public static final enum DroneType NAZA;
        public static final enum DroneType NoFlyc;
        public static final enum DroneType None;
        public static final enum DroneType OpenFrame;
        public static final enum DroneType Orange2;
        public static final enum DroneType P34K;
        public static final enum DroneType P3C;
        public static final enum DroneType P3S;
        public static final enum DroneType P3SE;
        public static final enum DroneType P3X;
        public static final enum DroneType P4;
        public static final enum DroneType P4M;
        public static final enum DroneType PM420;
        public static final enum DroneType PM420PRO;
        public static final enum DroneType PM420PRO_RTK;
        public static final enum DroneType PM430PRO_RTK;
        public static final enum DroneType PM820;
        public static final enum DroneType PM820PRO;
        public static final enum DroneType Pomato;
        public static final enum DroneType PomatoRTK;
        public static final enum DroneType PomatoSdr;
        public static final enum DroneType Potato;
        public static final enum DroneType Unknown;
        public static final enum DroneType WKM;
        public static final enum DroneType WM230;
        public static final enum DroneType WM240;
        public static final enum DroneType WM245;
        public static final enum DroneType WM247;
        private int _value;
        private static volatile DroneType[] sValues;
        public static final enum DroneType wm220;

        static {
        }

        private DroneType(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static DroneType find(int v) {
        }

        public int value() {
        }

        public static DroneType valueOf(String s) {
        }

        public static DroneType[] values() {
            return (DroneType[])DroneType.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FLIGHT_ACTION extends Enum {
        private static final FLIGHT_ACTION[] $VALUES;
        public static final enum FLIGHT_ACTION AIRPORT_AVOID_LANDING;
        public static final enum FLIGHT_ACTION API_AUTO_GOHOME;
        public static final enum FLIGHT_ACTION API_AUTO_LANDING;
        public static final enum FLIGHT_ACTION API_AUTO_TAKEOFF;
        public static final enum FLIGHT_ACTION APP_AUTO_GOHOME;
        public static final enum FLIGHT_ACTION APP_AUTO_LANDING;
        public static final enum FLIGHT_ACTION APP_AUTO_TAKEOFF;
        public static final enum FLIGHT_ACTION APP_REQUEST_FORCE_LANDING;
        public static final enum FLIGHT_ACTION APP_WP_MISSION;
        public static final enum FLIGHT_ACTION AVOID_GROUND_LANDING;
        public static final enum FLIGHT_ACTION BATTERY_FORCE_LANDING;
        public static final enum FLIGHT_ACTION FAKEBATTERY_LANDING;
        public static final enum FLIGHT_ACTION GOHOME_AVOID;
        public static final enum FLIGHT_ACTION GOHOME_FINISH;
        public static final enum FLIGHT_ACTION IMUERROR_RTH;
        public static final enum FLIGHT_ACTION LANDING_FOR_PLANE;
        public static final enum FLIGHT_ACTION LOW_VOLTAGE_GOHOME;
        public static final enum FLIGHT_ACTION LOW_VOLTAGE_LANDING;
        public static final enum FLIGHT_ACTION MC_PROTECT_GOHOME;
        public static final enum FLIGHT_ACTION MOTORBLOCK_LANDING;
        public static final enum FLIGHT_ACTION NONE;
        public static final enum FLIGHT_ACTION OUTOF_CONTROL_GOHOME;
        public static final enum FLIGHT_ACTION RC_ASSISTANT_TAKEOFF;
        public static final enum FLIGHT_ACTION RC_AUTO_LANDING;
        public static final enum FLIGHT_ACTION RC_AUTO_TAKEOFF;
        public static final enum FLIGHT_ACTION RC_ONEKEY_GOHOME;
        public static final enum FLIGHT_ACTION RTH_COMING_OBSTACLE_LANDING;
        public static final enum FLIGHT_ACTION SERIOUS_LOW_VOLTAGE_LANDING;
        public static final enum FLIGHT_ACTION SMART_POWER_GOHOME;
        public static final enum FLIGHT_ACTION SMART_POWER_LANDING;
        public static final enum FLIGHT_ACTION TOO_CLOSE_GOHOME_LANDING;
        public static final enum FLIGHT_ACTION TOO_FAR_GOHOME_LANDING;
        public static final enum FLIGHT_ACTION VERT_LOW_LIMIT_LANDING;
        public static final enum FLIGHT_ACTION WARNING_POWER_GOHOME;
        public static final enum FLIGHT_ACTION WARNING_POWER_LANDING;
        public static final enum FLIGHT_ACTION WP_AUTO_TAKEOFF;
        private int _value;
        private static volatile FLIGHT_ACTION[] sValues;

        static {
        }

        private FLIGHT_ACTION(String s, int v, int v1) {
            super(s, v);
            this._value = 0;
            this._value = v1;
        }

        public boolean belongsTo(int v) {
        }

        public static FLIGHT_ACTION find(int v) {
        }

        public int value() {
        }

        public static FLIGHT_ACTION valueOf(String s) {
        }

        public static FLIGHT_ACTION[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FLYC_STATE extends Enum {
        private static final FLYC_STATE[] $VALUES;
        public static final enum FLYC_STATE AssitedTakeoff;
        public static final enum FLYC_STATE Atti;
        public static final enum FLYC_STATE AttiLangding;
        public static final enum FLYC_STATE Atti_CL;
        public static final enum FLYC_STATE Atti_Hover;
        public static final enum FLYC_STATE Atti_Limited;
        public static final enum FLYC_STATE AutoLanding;
        public static final enum FLYC_STATE AutoTakeoff;
        public static final enum FLYC_STATE Cinematic;
        public static final enum FLYC_STATE ClickGo;
        public static final enum FLYC_STATE DETOUR;
        public static final enum FLYC_STATE ENGINE_START;
        public static final enum FLYC_STATE FORCE_LANDING;
        public static final enum FLYC_STATE FPV;
        public static final enum FLYC_STATE Farming;
        public static final enum FLYC_STATE GPS_Atti;
        public static final enum FLYC_STATE GPS_Blake;
        public static final enum FLYC_STATE GPS_CL;
        public static final enum FLYC_STATE GPS_HomeLock;
        public static final enum FLYC_STATE GPS_HotPoint;
        public static final enum FLYC_STATE GoHome;
        public static final enum FLYC_STATE Hover;
        public static final enum FLYC_STATE Joystick;
        public static final enum FLYC_STATE MOTOR_STOP_LANDING;
        public static final enum FLYC_STATE Manula;
        public static final enum FLYC_STATE NOVICE;
        public static final enum FLYC_STATE NaviGo;
        public static final enum FLYC_STATE NaviMissionFollow;
        public static final enum FLYC_STATE NaviSubMode_Draw;
        public static final enum FLYC_STATE NaviSubMode_Pointing;
        public static final enum FLYC_STATE NaviSubMode_Tracking;
        public static final enum FLYC_STATE OMNI_MOVING;
        public static final enum FLYC_STATE OTHER;
        public static final enum FLYC_STATE PALM_CONTROL;
        public static final enum FLYC_STATE PANO;
        public static final enum FLYC_STATE POI_WITH_VISION;
        public static final enum FLYC_STATE QUICK_SHOT;
        public static final enum FLYC_STATE SMART_TRACK;
        public static final enum FLYC_STATE SPORT;
        public static final enum FLYC_STATE TERRAIN_TRACKING;
        public static final enum FLYC_STATE TIME_LAPSE;
        public static final enum FLYC_STATE TRACK_HEADLOCK;
        public static final enum FLYC_STATE TRIPOD_GPS;
        private int data;
        private static volatile FLYC_STATE[] sValues;

        static {
            FLYC_STATE.Manula = new FLYC_STATE("Manula", 0, 0);
            FLYC_STATE.Atti = new FLYC_STATE("Atti", 1, 1);
            FLYC_STATE.Atti_CL = new FLYC_STATE("Atti_CL", 2, 2);
            FLYC_STATE.Atti_Hover = new FLYC_STATE("Atti_Hover", 3, 3);
            FLYC_STATE.Hover = new FLYC_STATE("Hover", 4, 4);
            FLYC_STATE.GPS_Blake = new FLYC_STATE("GPS_Blake", 5, 5);
            FLYC_STATE.GPS_Atti = new FLYC_STATE("GPS_Atti", 6, 6);
            FLYC_STATE.GPS_CL = new FLYC_STATE("GPS_CL", 7, 7);
            FLYC_STATE.GPS_HomeLock = new FLYC_STATE("GPS_HomeLock", 8, 8);
            FLYC_STATE.GPS_HotPoint = new FLYC_STATE("GPS_HotPoint", 9, 9);
            FLYC_STATE.AssitedTakeoff = new FLYC_STATE("AssitedTakeoff", 10, 10);
            FLYC_STATE.AutoTakeoff = new FLYC_STATE("AutoTakeoff", 11, 11);
            FLYC_STATE.AutoLanding = new FLYC_STATE("AutoLanding", 12, 12);
            FLYC_STATE.AttiLangding = new FLYC_STATE("AttiLangding", 13, 13);
            FLYC_STATE.NaviGo = new FLYC_STATE("NaviGo", 14, 14);
            FLYC_STATE.GoHome = new FLYC_STATE("GoHome", 15, 15);
            FLYC_STATE.ClickGo = new FLYC_STATE("ClickGo", 16, 16);
            FLYC_STATE.Joystick = new FLYC_STATE("Joystick", 17, 17);
            FLYC_STATE.Cinematic = new FLYC_STATE("Cinematic", 18, 19);
            FLYC_STATE.Atti_Limited = new FLYC_STATE("Atti_Limited", 19, 23);
            FLYC_STATE.NaviSubMode_Draw = new FLYC_STATE("NaviSubMode_Draw", 20, 24);
            FLYC_STATE.NaviMissionFollow = new FLYC_STATE("NaviMissionFollow", 21, 25);
            FLYC_STATE.NaviSubMode_Tracking = new FLYC_STATE("NaviSubMode_Tracking", 22, 26);
            FLYC_STATE.NaviSubMode_Pointing = new FLYC_STATE("NaviSubMode_Pointing", 23, 27);
            FLYC_STATE.PANO = new FLYC_STATE("PANO", 24, 28);
            FLYC_STATE.Farming = new FLYC_STATE("Farming", 25, 29);
            FLYC_STATE.FPV = new FLYC_STATE("FPV", 26, 30);
            FLYC_STATE.SPORT = new FLYC_STATE("SPORT", 27, 0x1F);
            FLYC_STATE.NOVICE = new FLYC_STATE("NOVICE", 28, 0x20);
            FLYC_STATE.FORCE_LANDING = new FLYC_STATE("FORCE_LANDING", 29, 33);
            FLYC_STATE.TERRAIN_TRACKING = new FLYC_STATE("TERRAIN_TRACKING", 30, 35);
            FLYC_STATE.PALM_CONTROL = new FLYC_STATE("PALM_CONTROL", 0x1F, 36);
            FLYC_STATE.QUICK_SHOT = new FLYC_STATE("QUICK_SHOT", 0x20, 37);
            FLYC_STATE.TRIPOD_GPS = new FLYC_STATE("TRIPOD_GPS", 33, 38);
            FLYC_STATE.TRACK_HEADLOCK = new FLYC_STATE("TRACK_HEADLOCK", 34, 39);
            FLYC_STATE.ENGINE_START = new FLYC_STATE("ENGINE_START", 35, 41);
            FLYC_STATE.DETOUR = new FLYC_STATE("DETOUR", 36, 43);
            FLYC_STATE.TIME_LAPSE = new FLYC_STATE("TIME_LAPSE", 37, 46);
            FLYC_STATE.POI_WITH_VISION = new FLYC_STATE("POI_WITH_VISION", 38, 50);
            FLYC_STATE.OMNI_MOVING = new FLYC_STATE("OMNI_MOVING", 39, 49);
            FLYC_STATE.SMART_TRACK = new FLYC_STATE("SMART_TRACK", 40, 51);
            FLYC_STATE.MOTOR_STOP_LANDING = new FLYC_STATE("MOTOR_STOP_LANDING", 41, 52);
            FLYC_STATE.OTHER = new FLYC_STATE("OTHER", 42, 100);
            FLYC_STATE.$VALUES = new FLYC_STATE[]{FLYC_STATE.Manula, FLYC_STATE.Atti, FLYC_STATE.Atti_CL, FLYC_STATE.Atti_Hover, FLYC_STATE.Hover, FLYC_STATE.GPS_Blake, FLYC_STATE.GPS_Atti, FLYC_STATE.GPS_CL, FLYC_STATE.GPS_HomeLock, FLYC_STATE.GPS_HotPoint, FLYC_STATE.AssitedTakeoff, FLYC_STATE.AutoTakeoff, FLYC_STATE.AutoLanding, FLYC_STATE.AttiLangding, FLYC_STATE.NaviGo, FLYC_STATE.GoHome, FLYC_STATE.ClickGo, FLYC_STATE.Joystick, FLYC_STATE.Cinematic, FLYC_STATE.Atti_Limited, FLYC_STATE.NaviSubMode_Draw, FLYC_STATE.NaviMissionFollow, FLYC_STATE.NaviSubMode_Tracking, FLYC_STATE.NaviSubMode_Pointing, FLYC_STATE.PANO, FLYC_STATE.Farming, FLYC_STATE.FPV, FLYC_STATE.SPORT, FLYC_STATE.NOVICE, FLYC_STATE.FORCE_LANDING, FLYC_STATE.TERRAIN_TRACKING, FLYC_STATE.PALM_CONTROL, FLYC_STATE.QUICK_SHOT, FLYC_STATE.TRIPOD_GPS, FLYC_STATE.TRACK_HEADLOCK, FLYC_STATE.ENGINE_START, FLYC_STATE.DETOUR, FLYC_STATE.TIME_LAPSE, FLYC_STATE.POI_WITH_VISION, FLYC_STATE.OMNI_MOVING, FLYC_STATE.SMART_TRACK, FLYC_STATE.MOTOR_STOP_LANDING, FLYC_STATE.OTHER};
            FLYC_STATE.sValues = null;
        }

        private FLYC_STATE(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static FLYC_STATE find(int v) {
        }

        public int value() {
        }

        public static FLYC_STATE valueOf(String s) {
            return (FLYC_STATE)Enum.valueOf(FLYC_STATE.class, s);
        }

        public static FLYC_STATE[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GOHOME_STATUS extends Enum {
        private static final GOHOME_STATUS[] $VALUES;
        public static final enum GOHOME_STATUS ALIGN;
        public static final enum GOHOME_STATUS ASCENDING;
        public static final enum GOHOME_STATUS BRAKING;
        public static final enum GOHOME_STATUS BYPASSING;
        public static final enum GOHOME_STATUS CRUISE;
        public static final enum GOHOME_STATUS OTHER;
        public static final enum GOHOME_STATUS PREASCENDING;
        public static final enum GOHOME_STATUS STANDBY;
        private int data;
        private static volatile GOHOME_STATUS[] sValues;

        static {
            GOHOME_STATUS.STANDBY = new GOHOME_STATUS("STANDBY", 0, 0);
            GOHOME_STATUS.PREASCENDING = new GOHOME_STATUS("PREASCENDING", 1, 1);
            GOHOME_STATUS.ALIGN = new GOHOME_STATUS("ALIGN", 2, 2);
            GOHOME_STATUS.ASCENDING = new GOHOME_STATUS("ASCENDING", 3, 3);
            GOHOME_STATUS.CRUISE = new GOHOME_STATUS("CRUISE", 4, 4);
            GOHOME_STATUS.BRAKING = new GOHOME_STATUS("BRAKING", 5, 5);
            GOHOME_STATUS.BYPASSING = new GOHOME_STATUS("BYPASSING", 6, 6);
            GOHOME_STATUS.OTHER = new GOHOME_STATUS("OTHER", 7, 7);
            GOHOME_STATUS.$VALUES = new GOHOME_STATUS[]{GOHOME_STATUS.STANDBY, GOHOME_STATUS.PREASCENDING, GOHOME_STATUS.ALIGN, GOHOME_STATUS.ASCENDING, GOHOME_STATUS.CRUISE, GOHOME_STATUS.BRAKING, GOHOME_STATUS.BYPASSING, GOHOME_STATUS.OTHER};
            GOHOME_STATUS.sValues = null;
        }

        private GOHOME_STATUS(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static GOHOME_STATUS find(int v) {
        }

        public int value() {
        }

        public static GOHOME_STATUS valueOf(String s) {
            return (GOHOME_STATUS)Enum.valueOf(GOHOME_STATUS.class, s);
        }

        public static GOHOME_STATUS[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class IMU_INITFAIL_REASON extends Enum {
        private static final IMU_INITFAIL_REASON[] $VALUES;
        public static final enum IMU_INITFAIL_REASON AcceBiasTooLarge;
        public static final enum IMU_INITFAIL_REASON AcceDead;
        public static final enum IMU_INITFAIL_REASON AcceMoveTooLarge;
        public static final enum IMU_INITFAIL_REASON BarometerDead;
        public static final enum IMU_INITFAIL_REASON BarometerNegative;
        public static final enum IMU_INITFAIL_REASON BarometerNoiseTooLarge;
        public static final enum IMU_INITFAIL_REASON ColletingData;
        public static final enum IMU_INITFAIL_REASON CompassDead;
        public static final enum IMU_INITFAIL_REASON CompassModTooLarge;
        public static final enum IMU_INITFAIL_REASON CompassNoiseTooLarge;
        public static final enum IMU_INITFAIL_REASON GyroBiasTooLarge;
        public static final enum IMU_INITFAIL_REASON GyroDead;
        public static final enum IMU_INITFAIL_REASON McHeaderMoved;
        public static final enum IMU_INITFAIL_REASON McVirbrated;
        public static final enum IMU_INITFAIL_REASON MonitorError;
        public static final enum IMU_INITFAIL_REASON None;
        public static final enum IMU_INITFAIL_REASON WaitingMcStationary;
        private int _value;
        private static volatile IMU_INITFAIL_REASON[] sValues;

        static {
        }

        private IMU_INITFAIL_REASON(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static IMU_INITFAIL_REASON find(int v) {
            if(IMU_INITFAIL_REASON.sValues == null) {
                IMU_INITFAIL_REASON.sValues = IMU_INITFAIL_REASON.values();
            }
            IMU_INITFAIL_REASON[] arr_dataOsdGetPushCommon$IMU_INITFAIL_REASON = IMU_INITFAIL_REASON.sValues;
            for(int v1 = 0; v1 < arr_dataOsdGetPushCommon$IMU_INITFAIL_REASON.length; ++v1) {
                IMU_INITFAIL_REASON dataOsdGetPushCommon$IMU_INITFAIL_REASON0 = arr_dataOsdGetPushCommon$IMU_INITFAIL_REASON[v1];
                if(dataOsdGetPushCommon$IMU_INITFAIL_REASON0._equals(v)) {
                    return dataOsdGetPushCommon$IMU_INITFAIL_REASON0;
                }
            }
            return IMU_INITFAIL_REASON.None;
        }

        public int value() {
        }

        public static IMU_INITFAIL_REASON valueOf(String s) {
        }

        public static IMU_INITFAIL_REASON[] values() {
            return (IMU_INITFAIL_REASON[])IMU_INITFAIL_REASON.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MotorFailReason extends Enum {
        private static final MotorFailReason[] $VALUES;
        public static final enum MotorFailReason AUTO_TAKEOFF_LANCH_FAILED;
        public static final enum MotorFailReason ENGINE_START_FAILED;
        public static final enum MotorFailReason ESC_PART_EMPTY_ON_GRD;
        public static final enum MotorFailReason ESC_STALL_NEAR_GROUND;
        public static final enum MotorFailReason ESC_UNBALANCE_ON_GRD;
        public static final enum MotorFailReason OTHER;
        public static final enum MotorFailReason ROLL_OVER_ON_GRD;
        public static final enum MotorFailReason TAKEOFF_EXCEPTION;
        private int _value;
        private static volatile MotorFailReason[] sValues;

        static {
        }

        private MotorFailReason(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static MotorFailReason find(int v) {
        }

        public int value() {
            return this._value;
        }

        public static MotorFailReason valueOf(String s) {
        }

        public static MotorFailReason[] values() {
            return (MotorFailReason[])MotorFailReason.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MotorStartFailedCause extends Enum {
        private static final MotorStartFailedCause[] $VALUES;
        public static final enum MotorStartFailedCause AcceletorBiasBig;
        public static final enum MotorStartFailedCause AcceletorError;
        public static final enum MotorStartFailedCause AircraftTypeMismatch;
        public static final enum MotorStartFailedCause AssistantProtected;
        public static final enum MotorStartFailedCause AttiAngleOver;
        public static final enum MotorStartFailedCause AttiError;
        public static final enum MotorStartFailedCause AttitudeAbNormal;
        public static final enum MotorStartFailedCause BARO_ABNORMAL;
        public static final enum MotorStartFailedCause BATTERY_EMBED_ERROR;
        public static final enum MotorStartFailedCause BATTERY_ICO_ERROR;
        public static final enum MotorStartFailedCause BATTERY_INSTALL_ERROR;
        public static final enum MotorStartFailedCause BATTERY_OVER_TEMPERATURE;
        public static final enum MotorStartFailedCause BE_IMPACT;
        public static final enum MotorStartFailedCause BarometerError;
        public static final enum MotorStartFailedCause BarometerNegative;
        public static final enum MotorStartFailedCause BarometerNoiseBig;
        public static final enum MotorStartFailedCause BatVersionError;
        public static final enum MotorStartFailedCause BatteryCellError;
        public static final enum MotorStartFailedCause BatteryCommuniteError;
        public static final enum MotorStartFailedCause BatteryNotReady;
        public static final enum MotorStartFailedCause BatteryOutputLow;
        public static final enum MotorStartFailedCause BiasError;
        public static final enum MotorStartFailedCause COMPASS_ABNORMAL;
        public static final enum MotorStartFailedCause COMPASS_IMU_ORI_NOT_MATCH;
        public static final enum MotorStartFailedCause COOLING_FAN_EXCEPTION;
        public static final enum MotorStartFailedCause CRASH;
        public static final enum MotorStartFailedCause CYRO_ABNORMAL;
        public static final enum MotorStartFailedCause CompassBig;
        public static final enum MotorStartFailedCause CompassCalibrating;
        public static final enum MotorStartFailedCause CompassError;
        public static final enum MotorStartFailedCause CompassFailed;
        public static final enum MotorStartFailedCause CompassNoiseBig;
        public static final enum MotorStartFailedCause DJI_MOTOR_FAIL_COUNTRY_LIMIT;
        public static final enum MotorStartFailedCause DeviceLocked;
        public static final enum MotorStartFailedCause DistanceLimit;
        public static final enum MotorStartFailedCause ESC_CALIBRATING;
        public static final enum MotorStartFailedCause ESC_ECHOING;
        public static final enum MotorStartFailedCause ESC_VERSION_NOT_MATCH;
        public static final enum MotorStartFailedCause EscError;
        public static final enum MotorStartFailedCause FC_BSP_ERROR;
        public static final enum MotorStartFailedCause FLASH_OPERATING;
        public static final enum MotorStartFailedCause FLIGHT_RESTRICTION_STRATEGY_ERROR;
        public static final enum MotorStartFailedCause FlyForbiddenError;
        public static final enum MotorStartFailedCause FoundUnfinishedModule;
        public static final enum MotorStartFailedCause GIMBAL_DISORDER;
        public static final enum MotorStartFailedCause GIMBAL_ESC_PITCH_NON_DATA;
        public static final enum MotorStartFailedCause GIMBAL_ESC_ROLL_NON_DATA;
        public static final enum MotorStartFailedCause GIMBAL_ESC_YAW_NON_DATA;
        public static final enum MotorStartFailedCause GIMBAL_FIRM_IS_UPDATING;
        public static final enum MotorStartFailedCause GIMBAL_GYRO_ABNORMAL;
        public static final enum MotorStartFailedCause GIMBAL_IS_CALIBRATING;
        public static final enum MotorStartFailedCause GIMBAL_PITCH_SHOCK;
        public static final enum MotorStartFailedCause GIMBAL_ROLL_SHOCK;
        public static final enum MotorStartFailedCause GIMBAL_YAW_SHOCK;
        public static final enum MotorStartFailedCause GPS_ABNORMAL;
        public static final enum MotorStartFailedCause GPS_DISCONNECT;
        public static final enum MotorStartFailedCause GPS_SIGN_INVALID;
        public static final enum MotorStartFailedCause GyroscopeBiasBig;
        public static final enum MotorStartFailedCause GyroscopeError;
        public static final enum MotorStartFailedCause IMUNeedCalibration;
        public static final enum MotorStartFailedCause IMUNoconnection;
        public static final enum MotorStartFailedCause IMUSNError;
        public static final enum MotorStartFailedCause IMUWarning;
        public static final enum MotorStartFailedCause IMU_ORI_NOT_MATCH;
        public static final enum MotorStartFailedCause IMUcCalibrationFinished;
        public static final enum MotorStartFailedCause INVALID_FLOAT;
        public static final enum MotorStartFailedCause INVALID_VERSION;
        public static final enum MotorStartFailedCause ImuInitError;
        public static final enum MotorStartFailedCause ImuingError;
        public static final enum MotorStartFailedCause InvalidSn;
        public static final enum MotorStartFailedCause LOCK_BY_APP;
        public static final enum MotorStartFailedCause LOW_VERSION_OF_BATTERY;
        public static final enum MotorStartFailedCause LowVoltage;
        public static final enum MotorStartFailedCause M600_BAT_AUTH_ERR;
        public static final enum MotorStartFailedCause M600_BAT_COMM_ERR;
        public static final enum MotorStartFailedCause M600_BAT_DIF_VOLT_LARGE_1;
        public static final enum MotorStartFailedCause M600_BAT_DIF_VOLT_LARGE_2;
        public static final enum MotorStartFailedCause M600_BAT_TOO_LITTLE;
        public static final enum MotorStartFailedCause MAJOR_ACC_GYRO_CHANGE;
        public static final enum MotorStartFailedCause MOTOR_AUTO_TAKEOFF_FAIL;
        public static final enum MotorStartFailedCause MOTOR_LESS_PADDLE;
        public static final enum MotorStartFailedCause MOTOR_START_ERROR;
        public static final enum MotorStartFailedCause MOTOR_STUCK;
        public static final enum MotorStartFailedCause MOTOR_UNBALANCED;
        public static final enum MotorStartFailedCause NS_ABNORMAL;
        public static final enum MotorStartFailedCause None;
        public static final enum MotorStartFailedCause NoviceProtected;
        public static final enum MotorStartFailedCause OTHER;
        public static final enum MotorStartFailedCause PackMode;
        public static final enum MotorStartFailedCause RCCalibration;
        public static final enum MotorStartFailedCause RCCalibrationException;
        public static final enum MotorStartFailedCause RCCalibrationException2;
        public static final enum MotorStartFailedCause RCCalibrationException3;
        public static final enum MotorStartFailedCause RCCalibrationUnfinished;
        public static final enum MotorStartFailedCause RC_NEED_CALI;
        public static final enum MotorStartFailedCause RC_THROTTLE_IS_NOT_IN_MIDDLE;
        public static final enum MotorStartFailedCause REMOTE_USB_CONNECTED;
        public static final enum MotorStartFailedCause RTK_BAD_SIGNAL;
        public static final enum MotorStartFailedCause RTK_DEVIATION_ERROR;
        public static final enum MotorStartFailedCause RTK_YAW_NOT_FIX;
        public static final enum MotorStartFailedCause SDCardException;
        public static final enum MotorStartFailedCause START_FLY_HEIGHT_ERROR;
        public static final enum MotorStartFailedCause STOP_BY_APP;
        public static final enum MotorStartFailedCause SeriouLowPower;
        public static final enum MotorStartFailedCause SeriouLowVoltage;
        public static final enum MotorStartFailedCause SimulatorMode;
        public static final enum MotorStartFailedCause SimulatorStarted;
        public static final enum MotorStartFailedCause SmartLowToLand;
        public static final enum MotorStartFailedCause SystemUpgrade;
        public static final enum MotorStartFailedCause TAKEOFF_ROLLOVER;
        public static final enum MotorStartFailedCause TOPOLOGY_ABNORMAL;
        public static final enum MotorStartFailedCause UnActive;
        public static final enum MotorStartFailedCause VOLTAGE_OF_BATTERY_IS_TOO_HIGH;
        private final int maxValue;
        private final int minValue;
        private int relValue;
        private static volatile MotorStartFailedCause[] sValues;

        static {
            MotorStartFailedCause.None = new MotorStartFailedCause("None", 0, 0);
            MotorStartFailedCause.CompassError = new MotorStartFailedCause("CompassError", 1, 1);
            MotorStartFailedCause.AssistantProtected = new MotorStartFailedCause("AssistantProtected", 2, 2);
            MotorStartFailedCause.DeviceLocked = new MotorStartFailedCause("DeviceLocked", 3, 3);
            MotorStartFailedCause.DistanceLimit = new MotorStartFailedCause("DistanceLimit", 4, 4);
            MotorStartFailedCause.IMUNeedCalibration = new MotorStartFailedCause("IMUNeedCalibration", 5, 5);
            MotorStartFailedCause.IMUSNError = new MotorStartFailedCause("IMUSNError", 6, 6);
            MotorStartFailedCause.IMUWarning = new MotorStartFailedCause("IMUWarning", 7, 7);
            MotorStartFailedCause.CompassCalibrating = new MotorStartFailedCause("CompassCalibrating", 8, 8);
            MotorStartFailedCause.AttiError = new MotorStartFailedCause("AttiError", 9, 9);
            MotorStartFailedCause.NoviceProtected = new MotorStartFailedCause("NoviceProtected", 10, 10);
            MotorStartFailedCause.BatteryCellError = new MotorStartFailedCause("BatteryCellError", 11, 11);
            MotorStartFailedCause.BatteryCommuniteError = new MotorStartFailedCause("BatteryCommuniteError", 12, 12);
            MotorStartFailedCause.SeriouLowVoltage = new MotorStartFailedCause("SeriouLowVoltage", 13, 13);
            MotorStartFailedCause.SeriouLowPower = new MotorStartFailedCause("SeriouLowPower", 14, 14);
            MotorStartFailedCause.LowVoltage = new MotorStartFailedCause("LowVoltage", 15, 15);
            MotorStartFailedCause.BatteryOutputLow = new MotorStartFailedCause("BatteryOutputLow", 16, 16);
            MotorStartFailedCause.SmartLowToLand = new MotorStartFailedCause("SmartLowToLand", 17, 17);
            MotorStartFailedCause.BatteryNotReady = new MotorStartFailedCause("BatteryNotReady", 18, 18);
            MotorStartFailedCause.SimulatorMode = new MotorStartFailedCause("SimulatorMode", 19, 19);
            MotorStartFailedCause.PackMode = new MotorStartFailedCause("PackMode", 20, 20);
            MotorStartFailedCause.AttitudeAbNormal = new MotorStartFailedCause("AttitudeAbNormal", 21, 21);
            MotorStartFailedCause.UnActive = new MotorStartFailedCause("UnActive", 22, 22);
            MotorStartFailedCause.FlyForbiddenError = new MotorStartFailedCause("FlyForbiddenError", 23, 23);
            MotorStartFailedCause.BiasError = new MotorStartFailedCause("BiasError", 24, 24);
            MotorStartFailedCause.EscError = new MotorStartFailedCause("EscError", 25, 25);
            MotorStartFailedCause.ImuInitError = new MotorStartFailedCause("ImuInitError", 26, 26);
            MotorStartFailedCause.SystemUpgrade = new MotorStartFailedCause("SystemUpgrade", 27, 27);
            MotorStartFailedCause.SimulatorStarted = new MotorStartFailedCause("SimulatorStarted", 28, 28);
            MotorStartFailedCause.ImuingError = new MotorStartFailedCause("ImuingError", 29, 29);
            MotorStartFailedCause.AttiAngleOver = new MotorStartFailedCause("AttiAngleOver", 30, 30);
            MotorStartFailedCause.GyroscopeError = new MotorStartFailedCause("GyroscopeError", 0x1F, 0x1F);
            MotorStartFailedCause.AcceletorError = new MotorStartFailedCause("AcceletorError", 0x20, 0x20);
            MotorStartFailedCause.CompassFailed = new MotorStartFailedCause("CompassFailed", 33, 33);
            MotorStartFailedCause.BarometerError = new MotorStartFailedCause("BarometerError", 34, 34);
            MotorStartFailedCause.BarometerNegative = new MotorStartFailedCause("BarometerNegative", 35, 35);
            MotorStartFailedCause.CompassBig = new MotorStartFailedCause("CompassBig", 36, 36);
            MotorStartFailedCause.GyroscopeBiasBig = new MotorStartFailedCause("GyroscopeBiasBig", 37, 37);
            MotorStartFailedCause.AcceletorBiasBig = new MotorStartFailedCause("AcceletorBiasBig", 38, 38);
            MotorStartFailedCause.CompassNoiseBig = new MotorStartFailedCause("CompassNoiseBig", 39, 39);
            MotorStartFailedCause.BarometerNoiseBig = new MotorStartFailedCause("BarometerNoiseBig", 40, 40);
            MotorStartFailedCause.InvalidSn = new MotorStartFailedCause("InvalidSn", 41, 41);
            MotorStartFailedCause.FLASH_OPERATING = new MotorStartFailedCause("FLASH_OPERATING", 42, 44);
            MotorStartFailedCause.GPS_DISCONNECT = new MotorStartFailedCause("GPS_DISCONNECT", 43, 45);
            MotorStartFailedCause.SDCardException = new MotorStartFailedCause("SDCardException", 44, 0x2F);
            MotorStartFailedCause.IMUNoconnection = new MotorStartFailedCause("IMUNoconnection", 45, 61);
            MotorStartFailedCause.RCCalibration = new MotorStartFailedCause("RCCalibration", 46, 62);
            MotorStartFailedCause.RCCalibrationException = new MotorStartFailedCause("RCCalibrationException", 0x2F, 0x3F);
            MotorStartFailedCause.RCCalibrationUnfinished = new MotorStartFailedCause("RCCalibrationUnfinished", 0x30, 0x40);
            MotorStartFailedCause.RCCalibrationException2 = new MotorStartFailedCause("RCCalibrationException2", 49, 65);
            MotorStartFailedCause.RCCalibrationException3 = new MotorStartFailedCause("RCCalibrationException3", 50, 66);
            MotorStartFailedCause.AircraftTypeMismatch = new MotorStartFailedCause("AircraftTypeMismatch", 51, 67);
            MotorStartFailedCause.FoundUnfinishedModule = new MotorStartFailedCause("FoundUnfinishedModule", 52, 68);
            MotorStartFailedCause.CYRO_ABNORMAL = new MotorStartFailedCause("CYRO_ABNORMAL", 53, 70);
            MotorStartFailedCause.BARO_ABNORMAL = new MotorStartFailedCause("BARO_ABNORMAL", 54, 71);
            MotorStartFailedCause.COMPASS_ABNORMAL = new MotorStartFailedCause("COMPASS_ABNORMAL", 55, 72);
            MotorStartFailedCause.GPS_ABNORMAL = new MotorStartFailedCause("GPS_ABNORMAL", 56, 73);
            MotorStartFailedCause.NS_ABNORMAL = new MotorStartFailedCause("NS_ABNORMAL", 57, 74);
            MotorStartFailedCause.TOPOLOGY_ABNORMAL = new MotorStartFailedCause("TOPOLOGY_ABNORMAL", 58, 75);
            MotorStartFailedCause.RC_NEED_CALI = new MotorStartFailedCause("RC_NEED_CALI", 59, 76);
            MotorStartFailedCause.INVALID_FLOAT = new MotorStartFailedCause("INVALID_FLOAT", 60, 77);
            MotorStartFailedCause.M600_BAT_TOO_LITTLE = new MotorStartFailedCause("M600_BAT_TOO_LITTLE", 61, 78);
            MotorStartFailedCause.M600_BAT_AUTH_ERR = new MotorStartFailedCause("M600_BAT_AUTH_ERR", 62, 0x4F);
            MotorStartFailedCause.M600_BAT_COMM_ERR = new MotorStartFailedCause("M600_BAT_COMM_ERR", 0x3F, 80);
            MotorStartFailedCause.M600_BAT_DIF_VOLT_LARGE_1 = new MotorStartFailedCause("M600_BAT_DIF_VOLT_LARGE_1", 0x40, 81);
            MotorStartFailedCause.M600_BAT_DIF_VOLT_LARGE_2 = new MotorStartFailedCause("M600_BAT_DIF_VOLT_LARGE_2", 65, 82);
            MotorStartFailedCause.INVALID_VERSION = new MotorStartFailedCause("INVALID_VERSION", 66, 83);
            MotorStartFailedCause.GIMBAL_GYRO_ABNORMAL = new MotorStartFailedCause("GIMBAL_GYRO_ABNORMAL", 67, 84);
            MotorStartFailedCause.GIMBAL_ESC_PITCH_NON_DATA = new MotorStartFailedCause("GIMBAL_ESC_PITCH_NON_DATA", 68, 85);
            MotorStartFailedCause.GIMBAL_ESC_ROLL_NON_DATA = new MotorStartFailedCause("GIMBAL_ESC_ROLL_NON_DATA", 69, 86);
            MotorStartFailedCause.GIMBAL_ESC_YAW_NON_DATA = new MotorStartFailedCause("GIMBAL_ESC_YAW_NON_DATA", 70, 87);
            MotorStartFailedCause.GIMBAL_FIRM_IS_UPDATING = new MotorStartFailedCause("GIMBAL_FIRM_IS_UPDATING", 71, 88);
            MotorStartFailedCause.GIMBAL_DISORDER = new MotorStartFailedCause("GIMBAL_DISORDER", 72, 89);
            MotorStartFailedCause.GIMBAL_PITCH_SHOCK = new MotorStartFailedCause("GIMBAL_PITCH_SHOCK", 73, 90);
            MotorStartFailedCause.GIMBAL_ROLL_SHOCK = new MotorStartFailedCause("GIMBAL_ROLL_SHOCK", 74, 91);
            MotorStartFailedCause.GIMBAL_YAW_SHOCK = new MotorStartFailedCause("GIMBAL_YAW_SHOCK", 75, 92);
            MotorStartFailedCause.IMUcCalibrationFinished = new MotorStartFailedCause("IMUcCalibrationFinished", 76, 93);
            MotorStartFailedCause.TAKEOFF_ROLLOVER = new MotorStartFailedCause("TAKEOFF_ROLLOVER", 77, 94);
            MotorStartFailedCause.MOTOR_STUCK = new MotorStartFailedCause("MOTOR_STUCK", 78, 0x5F);
            MotorStartFailedCause.MOTOR_UNBALANCED = new MotorStartFailedCause("MOTOR_UNBALANCED", 0x4F, 0x60);
            MotorStartFailedCause.MOTOR_LESS_PADDLE = new MotorStartFailedCause("MOTOR_LESS_PADDLE", 80, 97);
            MotorStartFailedCause.MOTOR_START_ERROR = new MotorStartFailedCause("MOTOR_START_ERROR", 81, 98);
            MotorStartFailedCause.MOTOR_AUTO_TAKEOFF_FAIL = new MotorStartFailedCause("MOTOR_AUTO_TAKEOFF_FAIL", 82, 99);
            MotorStartFailedCause.BatVersionError = new MotorStartFailedCause("BatVersionError", 83, 101);
            MotorStartFailedCause.RTK_BAD_SIGNAL = new MotorStartFailedCause("RTK_BAD_SIGNAL", 84, 102);
            MotorStartFailedCause.RTK_DEVIATION_ERROR = new MotorStartFailedCause("RTK_DEVIATION_ERROR", 85, 103);
            MotorStartFailedCause.ESC_CALIBRATING = new MotorStartFailedCause("ESC_CALIBRATING", 86, 0x70);
            MotorStartFailedCause.GPS_SIGN_INVALID = new MotorStartFailedCause("GPS_SIGN_INVALID", 87, 0x71);
            MotorStartFailedCause.GIMBAL_IS_CALIBRATING = new MotorStartFailedCause("GIMBAL_IS_CALIBRATING", 88, 0x72);
            MotorStartFailedCause.LOCK_BY_APP = new MotorStartFailedCause("LOCK_BY_APP", 89, 0x73);
            MotorStartFailedCause.START_FLY_HEIGHT_ERROR = new MotorStartFailedCause("START_FLY_HEIGHT_ERROR", 90, 0x74);
            MotorStartFailedCause.ESC_VERSION_NOT_MATCH = new MotorStartFailedCause("ESC_VERSION_NOT_MATCH", 91, 0x75);
            MotorStartFailedCause.IMU_ORI_NOT_MATCH = new MotorStartFailedCause("IMU_ORI_NOT_MATCH", 92, 0x76);
            MotorStartFailedCause.STOP_BY_APP = new MotorStartFailedCause("STOP_BY_APP", 93, 0x77);
            MotorStartFailedCause.COMPASS_IMU_ORI_NOT_MATCH = new MotorStartFailedCause("COMPASS_IMU_ORI_NOT_MATCH", 94, 120);
            MotorStartFailedCause.ESC_ECHOING = new MotorStartFailedCause("ESC_ECHOING", 0x5F, 0x7A);
            MotorStartFailedCause.BATTERY_OVER_TEMPERATURE = new MotorStartFailedCause("BATTERY_OVER_TEMPERATURE", 0x60, 0x7B);
            MotorStartFailedCause.BATTERY_INSTALL_ERROR = new MotorStartFailedCause("BATTERY_INSTALL_ERROR", 97, 0x7C);
            MotorStartFailedCause.BE_IMPACT = new MotorStartFailedCause("BE_IMPACT", 98, 0x7D);
            MotorStartFailedCause.CRASH = new MotorStartFailedCause("CRASH", 99, 0x7F);
            MotorStartFailedCause.LOW_VERSION_OF_BATTERY = new MotorStartFailedCause("LOW_VERSION_OF_BATTERY", 100, 0x81);
            MotorStartFailedCause.VOLTAGE_OF_BATTERY_IS_TOO_HIGH = new MotorStartFailedCause("VOLTAGE_OF_BATTERY_IS_TOO_HIGH", 101, 130);
            MotorStartFailedCause.BATTERY_EMBED_ERROR = new MotorStartFailedCause("BATTERY_EMBED_ERROR", 102, 0x83);
            MotorStartFailedCause.COOLING_FAN_EXCEPTION = new MotorStartFailedCause("COOLING_FAN_EXCEPTION", 103, 0x84);
            MotorStartFailedCause.RC_THROTTLE_IS_NOT_IN_MIDDLE = new MotorStartFailedCause("RC_THROTTLE_IS_NOT_IN_MIDDLE", 104, 0x88);
            MotorStartFailedCause.FC_BSP_ERROR = new MotorStartFailedCause("FC_BSP_ERROR", 105, 0x8A);
            MotorStartFailedCause.FLIGHT_RESTRICTION_STRATEGY_ERROR = new MotorStartFailedCause("FLIGHT_RESTRICTION_STRATEGY_ERROR", 106, 0x8B);
            MotorStartFailedCause.RTK_YAW_NOT_FIX = new MotorStartFailedCause("RTK_YAW_NOT_FIX", 107, 0x8F);
            MotorStartFailedCause.MAJOR_ACC_GYRO_CHANGE = new MotorStartFailedCause("MAJOR_ACC_GYRO_CHANGE", 108, 0x90);
            MotorStartFailedCause.DJI_MOTOR_FAIL_COUNTRY_LIMIT = new MotorStartFailedCause("DJI_MOTOR_FAIL_COUNTRY_LIMIT", 109, 0x91);
            MotorStartFailedCause.BATTERY_ICO_ERROR = new MotorStartFailedCause("BATTERY_ICO_ERROR", 110, 0x92);
            MotorStartFailedCause.REMOTE_USB_CONNECTED = new MotorStartFailedCause("REMOTE_USB_CONNECTED", 0x6F, 200, 0xFF);
            MotorStartFailedCause.OTHER = new MotorStartFailedCause("OTHER", 0x70, 0x7FFFFFFF);
            MotorStartFailedCause.$VALUES = new MotorStartFailedCause[]{MotorStartFailedCause.None, MotorStartFailedCause.CompassError, MotorStartFailedCause.AssistantProtected, MotorStartFailedCause.DeviceLocked, MotorStartFailedCause.DistanceLimit, MotorStartFailedCause.IMUNeedCalibration, MotorStartFailedCause.IMUSNError, MotorStartFailedCause.IMUWarning, MotorStartFailedCause.CompassCalibrating, MotorStartFailedCause.AttiError, MotorStartFailedCause.NoviceProtected, MotorStartFailedCause.BatteryCellError, MotorStartFailedCause.BatteryCommuniteError, MotorStartFailedCause.SeriouLowVoltage, MotorStartFailedCause.SeriouLowPower, MotorStartFailedCause.LowVoltage, MotorStartFailedCause.BatteryOutputLow, MotorStartFailedCause.SmartLowToLand, MotorStartFailedCause.BatteryNotReady, MotorStartFailedCause.SimulatorMode, MotorStartFailedCause.PackMode, MotorStartFailedCause.AttitudeAbNormal, MotorStartFailedCause.UnActive, MotorStartFailedCause.FlyForbiddenError, MotorStartFailedCause.BiasError, MotorStartFailedCause.EscError, MotorStartFailedCause.ImuInitError, MotorStartFailedCause.SystemUpgrade, MotorStartFailedCause.SimulatorStarted, MotorStartFailedCause.ImuingError, MotorStartFailedCause.AttiAngleOver, MotorStartFailedCause.GyroscopeError, MotorStartFailedCause.AcceletorError, MotorStartFailedCause.CompassFailed, MotorStartFailedCause.BarometerError, MotorStartFailedCause.BarometerNegative, MotorStartFailedCause.CompassBig, MotorStartFailedCause.GyroscopeBiasBig, MotorStartFailedCause.AcceletorBiasBig, MotorStartFailedCause.CompassNoiseBig, MotorStartFailedCause.BarometerNoiseBig, MotorStartFailedCause.InvalidSn, MotorStartFailedCause.FLASH_OPERATING, MotorStartFailedCause.GPS_DISCONNECT, MotorStartFailedCause.SDCardException, MotorStartFailedCause.IMUNoconnection, MotorStartFailedCause.RCCalibration, MotorStartFailedCause.RCCalibrationException, MotorStartFailedCause.RCCalibrationUnfinished, MotorStartFailedCause.RCCalibrationException2, MotorStartFailedCause.RCCalibrationException3, MotorStartFailedCause.AircraftTypeMismatch, MotorStartFailedCause.FoundUnfinishedModule, MotorStartFailedCause.CYRO_ABNORMAL, MotorStartFailedCause.BARO_ABNORMAL, MotorStartFailedCause.COMPASS_ABNORMAL, MotorStartFailedCause.GPS_ABNORMAL, MotorStartFailedCause.NS_ABNORMAL, MotorStartFailedCause.TOPOLOGY_ABNORMAL, MotorStartFailedCause.RC_NEED_CALI, MotorStartFailedCause.INVALID_FLOAT, MotorStartFailedCause.M600_BAT_TOO_LITTLE, MotorStartFailedCause.M600_BAT_AUTH_ERR, MotorStartFailedCause.M600_BAT_COMM_ERR, MotorStartFailedCause.M600_BAT_DIF_VOLT_LARGE_1, MotorStartFailedCause.M600_BAT_DIF_VOLT_LARGE_2, MotorStartFailedCause.INVALID_VERSION, MotorStartFailedCause.GIMBAL_GYRO_ABNORMAL, MotorStartFailedCause.GIMBAL_ESC_PITCH_NON_DATA, MotorStartFailedCause.GIMBAL_ESC_ROLL_NON_DATA, MotorStartFailedCause.GIMBAL_ESC_YAW_NON_DATA, MotorStartFailedCause.GIMBAL_FIRM_IS_UPDATING, MotorStartFailedCause.GIMBAL_DISORDER, MotorStartFailedCause.GIMBAL_PITCH_SHOCK, MotorStartFailedCause.GIMBAL_ROLL_SHOCK, MotorStartFailedCause.GIMBAL_YAW_SHOCK, MotorStartFailedCause.IMUcCalibrationFinished, MotorStartFailedCause.TAKEOFF_ROLLOVER, MotorStartFailedCause.MOTOR_STUCK, MotorStartFailedCause.MOTOR_UNBALANCED, MotorStartFailedCause.MOTOR_LESS_PADDLE, MotorStartFailedCause.MOTOR_START_ERROR, MotorStartFailedCause.MOTOR_AUTO_TAKEOFF_FAIL, MotorStartFailedCause.BatVersionError, MotorStartFailedCause.RTK_BAD_SIGNAL, MotorStartFailedCause.RTK_DEVIATION_ERROR, MotorStartFailedCause.ESC_CALIBRATING, MotorStartFailedCause.GPS_SIGN_INVALID, MotorStartFailedCause.GIMBAL_IS_CALIBRATING, MotorStartFailedCause.LOCK_BY_APP, MotorStartFailedCause.START_FLY_HEIGHT_ERROR, MotorStartFailedCause.ESC_VERSION_NOT_MATCH, MotorStartFailedCause.IMU_ORI_NOT_MATCH, MotorStartFailedCause.STOP_BY_APP, MotorStartFailedCause.COMPASS_IMU_ORI_NOT_MATCH, MotorStartFailedCause.ESC_ECHOING, MotorStartFailedCause.BATTERY_OVER_TEMPERATURE, MotorStartFailedCause.BATTERY_INSTALL_ERROR, MotorStartFailedCause.BE_IMPACT, MotorStartFailedCause.CRASH, MotorStartFailedCause.LOW_VERSION_OF_BATTERY, MotorStartFailedCause.VOLTAGE_OF_BATTERY_IS_TOO_HIGH, MotorStartFailedCause.BATTERY_EMBED_ERROR, MotorStartFailedCause.COOLING_FAN_EXCEPTION, MotorStartFailedCause.RC_THROTTLE_IS_NOT_IN_MIDDLE, MotorStartFailedCause.FC_BSP_ERROR, MotorStartFailedCause.FLIGHT_RESTRICTION_STRATEGY_ERROR, MotorStartFailedCause.RTK_YAW_NOT_FIX, MotorStartFailedCause.MAJOR_ACC_GYRO_CHANGE, MotorStartFailedCause.DJI_MOTOR_FAIL_COUNTRY_LIMIT, MotorStartFailedCause.BATTERY_ICO_ERROR, MotorStartFailedCause.REMOTE_USB_CONNECTED, MotorStartFailedCause.OTHER};
            MotorStartFailedCause.sValues = null;
        }

        private MotorStartFailedCause(String s, int v, int v1) {
        }

        private MotorStartFailedCause(String s, int v, int v1, int v2) {
            super(s, v);
            this.relValue = 0;
            this.minValue = v1;
            this.maxValue = v2;
        }

        public boolean _equals(int v) {
        }

        public static MotorStartFailedCause find(int v) {
        }

        public int relValue() {
        }

        public static MotorStartFailedCause valueOf(String s) {
        }

        public static MotorStartFailedCause[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MotorStateEvent extends Enum {
        private static final MotorStateEvent[] $VALUES;
        public static final enum MotorStateEvent MOTOR_DOWN;
        public static final enum MotorStateEvent MOTOR_UP;

        static {
        }

        private MotorStateEvent(String s, int v) {
            super(s, v);
        }

        public static MotorStateEvent valueOf(String s) {
        }

        public static MotorStateEvent[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NON_GPS_CAUSE extends Enum {
        private static final NON_GPS_CAUSE[] $VALUES;
        public static final enum NON_GPS_CAUSE ALREADY;
        public static final enum NON_GPS_CAUSE COMPASS_ERROR_LARGE;
        public static final enum NON_GPS_CAUSE FORBIN;
        public static final enum NON_GPS_CAUSE GPSNUM_NONENOUGH;
        public static final enum NON_GPS_CAUSE GPS_HDOP_LARGE;
        public static final enum NON_GPS_CAUSE GPS_POSITION_NONMATCH;
        public static final enum NON_GPS_CAUSE SPEED_ERROR_LARGE;
        public static final enum NON_GPS_CAUSE UNKNOWN;
        public static final enum NON_GPS_CAUSE YAW_ERROR_LARGE;
        private int data;
        private static volatile NON_GPS_CAUSE[] sValues;

        static {
        }

        private NON_GPS_CAUSE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static NON_GPS_CAUSE find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static NON_GPS_CAUSE valueOf(String s) {
        }

        public static NON_GPS_CAUSE[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RcModeChannel extends Enum {
        private static final RcModeChannel[] $VALUES;
        public static final enum RcModeChannel CHANNEL_A;
        public static final enum RcModeChannel CHANNEL_F;
        public static final enum RcModeChannel CHANNEL_FARM;
        public static final enum RcModeChannel CHANNEL_FPV;
        public static final enum RcModeChannel CHANNEL_G;
        public static final enum RcModeChannel CHANNEL_M;
        public static final enum RcModeChannel CHANNEL_MANUAL;
        public static final enum RcModeChannel CHANNEL_NAV;
        public static final enum RcModeChannel CHANNEL_P;
        public static final enum RcModeChannel CHANNEL_S;
        public static final enum RcModeChannel CHANNEL_T;
        public static final enum RcModeChannel CHANNEL_UNKNOWN;
        private int _value;

        static {
        }

        private RcModeChannel(String s, int v, int v1) {
        }

        public boolean belongsTo(int v) {
            return this._value == v;
        }

        public static RcModeChannel find(int v, int v1, DroneType dataOsdGetPushCommon$DroneType0) {
        }

        public static RcModeChannel find(int v, int v1, DroneType dataOsdGetPushCommon$DroneType0, boolean z) {
            if(v1 >= 14 && (z)) {
                return DJIMcHelper.getInstance().HM(v);
            }
            if(DroneType.P4 != dataOsdGetPushCommon$DroneType0 && DroneType.wm220 != dataOsdGetPushCommon$DroneType0) {
                switch(v) {
                    case 0: {
                        return RcModeChannel.CHANNEL_F;
                    }
                    case 1: {
                        break;
                    }
                    default: {
                        return RcModeChannel.CHANNEL_P;
                    }
                }
                return RcModeChannel.CHANNEL_A;
            }
            if(v == 0) {
                return RcModeChannel.CHANNEL_A;
            }
            return v == 1 ? RcModeChannel.CHANNEL_S : RcModeChannel.CHANNEL_P;
        }

        private static boolean isValueMatchChannelAMode(int v) {
        }

        private static boolean isValueMatchChannelGMode(int v) {
        }

        private static boolean isValueMatchChannelMMode(int v) {
        }

        private static boolean isValueMatchChannelPMode(int v) {
        }

        private static boolean isValueMatchChannelSMode(int v) {
        }

        private static boolean isValueMatchChannelTMode(int v) {
        }

        public static RcModeChannel realFind(int v) {
        }

        public int value() {
        }

        public static RcModeChannel valueOf(String s) {
            return (RcModeChannel)Enum.valueOf(RcModeChannel.class, s);
        }

        public static RcModeChannel[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class RcModeChannelAfter16 extends Enum {
        private static final RcModeChannelAfter16[] $VALUES;
        public static final enum RcModeChannelAfter16 ATTI;
        public static final enum RcModeChannelAfter16 ATTI_GENTLE;
        public static final enum RcModeChannelAfter16 ATTI_MANUAL;
        public static final enum RcModeChannelAfter16 ATTI_SPORT;
        public static final enum RcModeChannelAfter16 FARM;
        public static final enum RcModeChannelAfter16 FPV;
        public static final enum RcModeChannelAfter16 GPS_ATTI;
        public static final enum RcModeChannelAfter16 GPS_GENTLE;
        public static final enum RcModeChannelAfter16 GPS_NORMAL;
        public static final enum RcModeChannelAfter16 GPS_SPORT;
        public static final enum RcModeChannelAfter16 MANUAL;
        public static final enum RcModeChannelAfter16 NAVIGATION;
        public static final enum RcModeChannelAfter16 OTHER;
        public static final enum RcModeChannelAfter16 T_MODE;
        private int _value;
        private static volatile RcModeChannelAfter16[] sValues;

        static {
            RcModeChannelAfter16.MANUAL = new RcModeChannelAfter16("MANUAL", 0, 0);
            RcModeChannelAfter16.ATTI = new RcModeChannelAfter16("ATTI", 1, 1);
            RcModeChannelAfter16.ATTI_GENTLE = new RcModeChannelAfter16("ATTI_GENTLE", 2, 2);
            RcModeChannelAfter16.ATTI_MANUAL = new RcModeChannelAfter16("ATTI_MANUAL", 3, 3);
            RcModeChannelAfter16.ATTI_SPORT = new RcModeChannelAfter16("ATTI_SPORT", 4, 4);
            RcModeChannelAfter16.GPS_ATTI = new RcModeChannelAfter16("GPS_ATTI", 5, 5);
            RcModeChannelAfter16.GPS_GENTLE = new RcModeChannelAfter16("GPS_GENTLE", 6, 6);
            RcModeChannelAfter16.GPS_NORMAL = new RcModeChannelAfter16("GPS_NORMAL", 7, 7);
            RcModeChannelAfter16.GPS_SPORT = new RcModeChannelAfter16("GPS_SPORT", 8, 8);
            RcModeChannelAfter16.NAVIGATION = new RcModeChannelAfter16("NAVIGATION", 9, 9);
            RcModeChannelAfter16.FPV = new RcModeChannelAfter16("FPV", 10, 10);
            RcModeChannelAfter16.FARM = new RcModeChannelAfter16("FARM", 11, 11);
            RcModeChannelAfter16.T_MODE = new RcModeChannelAfter16("T_MODE", 12, 12);
            RcModeChannelAfter16.OTHER = new RcModeChannelAfter16("OTHER", 13, 0xFF);
            RcModeChannelAfter16.$VALUES = new RcModeChannelAfter16[]{RcModeChannelAfter16.MANUAL, RcModeChannelAfter16.ATTI, RcModeChannelAfter16.ATTI_GENTLE, RcModeChannelAfter16.ATTI_MANUAL, RcModeChannelAfter16.ATTI_SPORT, RcModeChannelAfter16.GPS_ATTI, RcModeChannelAfter16.GPS_GENTLE, RcModeChannelAfter16.GPS_NORMAL, RcModeChannelAfter16.GPS_SPORT, RcModeChannelAfter16.NAVIGATION, RcModeChannelAfter16.FPV, RcModeChannelAfter16.FARM, RcModeChannelAfter16.T_MODE, RcModeChannelAfter16.OTHER};
            RcModeChannelAfter16.sValues = null;
        }

        private RcModeChannelAfter16(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static RcModeChannelAfter16 find(int v) {
        }

        public int value() {
        }

        public static RcModeChannelAfter16 valueOf(String s) {
        }

        public static RcModeChannelAfter16[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SDKCtrlDevice extends Enum {
        private static final SDKCtrlDevice[] $VALUES;
        public static final enum SDKCtrlDevice APP;
        public static final enum SDKCtrlDevice CAMERA;
        public static final enum SDKCtrlDevice ONBOARD_DEVICE;
        public static final enum SDKCtrlDevice OTHER;
        public static final enum SDKCtrlDevice RC;
        private int _value;

        static {
        }

        private SDKCtrlDevice(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static SDKCtrlDevice find(int v) {
            SDKCtrlDevice[] arr_dataOsdGetPushCommon$SDKCtrlDevice = SDKCtrlDevice.values();
            for(int v1 = 0; v1 < arr_dataOsdGetPushCommon$SDKCtrlDevice.length; ++v1) {
                SDKCtrlDevice dataOsdGetPushCommon$SDKCtrlDevice0 = arr_dataOsdGetPushCommon$SDKCtrlDevice[v1];
                if(dataOsdGetPushCommon$SDKCtrlDevice0._equals(v)) {
                    return dataOsdGetPushCommon$SDKCtrlDevice0;
                }
            }
            return SDKCtrlDevice.OTHER;
        }

        public int value() {
            return this._value;
        }

        public static SDKCtrlDevice valueOf(String s) {
        }

        public static SDKCtrlDevice[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TRIPOD_STATUS extends Enum {
        private static final TRIPOD_STATUS[] $VALUES;
        public static final enum TRIPOD_STATUS FOLD_COMPELTE;
        public static final enum TRIPOD_STATUS FOLOING;
        public static final enum TRIPOD_STATUS STOP_DEFORMATION;
        public static final enum TRIPOD_STATUS STRETCHING;
        public static final enum TRIPOD_STATUS STRETCH_COMPLETE;
        public static final enum TRIPOD_STATUS UNKNOWN;
        private byte _value;
        private static volatile TRIPOD_STATUS[] sValues;

        static {
        }

        private TRIPOD_STATUS(String s, int v, byte b) {
        }

        private boolean belongsTo(byte b) {
            return this._value == b;
        }

        public static TRIPOD_STATUS ofValue(byte b) {
        }

        public byte value() {
        }

        public static TRIPOD_STATUS valueOf(String s) {
        }

        public static TRIPOD_STATUS[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WindDirection extends Enum {
        private static final WindDirection[] $VALUES;
        public static final enum WindDirection EAST;
        public static final enum WindDirection NORTH;
        public static final enum WindDirection NORTH_EAST;
        public static final enum WindDirection NORTH_WEST;
        public static final enum WindDirection SOUTH;
        public static final enum WindDirection SOUTH_EAST;
        public static final enum WindDirection SOUTH_WEST;
        public static final enum WindDirection WEST;
        public static final enum WindDirection WINDLESS;
        private final int value;

        static {
        }

        private WindDirection(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public static WindDirection find(int v) {
        }

        public int value() {
        }

        public static WindDirection valueOf(String s) {
        }

        public static WindDirection[] values() {
            return (WindDirection[])WindDirection.$VALUES.clone();
        }
    }

    private static DataOsdGetPushCommon instance;

    static {
    }

    public DataOsdGetPushCommon() {
    }

    public DataOsdGetPushCommon(boolean z) {
    }

    public boolean canIOCWork() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public FLYC_COMMAND getAppCommand() {
    }

    public int getBattery() {
    }

    public BatteryType getBatteryType() {
    }

    public boolean getCompassError() {
    }

    public DroneType getDroneType() {
    }

    public FLIGHT_ACTION getFlightAction() {
    }

    public int getFlyTime() {
    }

    public FLYC_STATE getFlycState() {
    }

    public int getFlycVersion() {
    }

    public GOHOME_STATUS getGohomeStatus() {
    }

    public int getGpsLevel() {
    }

    public int getGpsNum() {
        return (short)(((Short)this.get(36, 1, Short.class)));
    }

    public int getHeight() {
    }

    public int getHoverStateCnt() {
    }

    public IMU_INITFAIL_REASON getIMUinitFailReason() {
        return IMU_INITFAIL_REASON.find(((Integer)this.get(49, 1, Integer.class)).intValue());
    }

    public static DataOsdGetPushCommon getInstance() {
    }

    public double getLatitude() {
        return ((double)(((Double)this.get(8, 8, Double.class)))) * 180.0 / 3.141593;
    }

    public double getLongitude() {
        return ((double)(((Double)this.get(0, 8, Double.class)))) * 180.0 / 3.141593;
    }

    public RcModeChannel getModeChannel() {
    }

    public RcModeChannel getModeChannelByFR() {
    }

    public MotorFailReason getMotorFailReason() {
        return MotorFailReason.find(((Integer)this.get(50, 1, Integer.class)).intValue());
    }

    public MotorStartFailedCause getMotorFailedCause() {
    }

    public int getMotorRevolution() {
        return (short)(((Short)this.get(44, 1, Short.class)));
    }

    public MotorStartFailedCause getMotorStartCauseNoStartAction() {
        return MotorStartFailedCause.find(((short)(((Short)this.get(51, 1, Short.class)))) & 0xFF);
    }

    public NON_GPS_CAUSE getNonGpsCause() {
    }

    public int getPitch() {
    }

    public boolean getRcState() {
    }

    public int getRoll() {
    }

    public SDKCtrlDevice getSDKCtrlDevice() {
    }

    public int getSwaveHeight() {
    }

    public int getVoltageWarning() {
        return (((int)(((Integer)this.get(0x20, 4, Integer.class)))) & 0x600) >>> 9;
    }

    public boolean getWaveError() {
    }

    public boolean getWaypointLimitMode() {
        return (((int)(((Integer)this.get(39, 1, Integer.class)))) & 16) == 16;
    }

    public WindDirection getWindDirection() {
    }

    public int getWindSpeed() {
    }

    public int getXSpeed() {
    }

    public int getYSpeed() {
    }

    public int getYaw() {
    }

    public int getZSpeed() {
    }

    public int groundOrSky() {
    }

    public boolean isAcceletorOverRange() {
        return (((int)(((Integer)this.get(0x20, 4, Integer.class)))) >>> 24 & 1) != 0;
    }

    public boolean isAllowImuInitfailReason() {
    }

    public boolean isBarometerDeadInAir() {
    }

    public boolean isGoHomeHeightModified() {
    }

    public boolean isGpsUsed() {
    }

    public boolean isImuInitError() {
    }

    public boolean isImuPreheatd() {
    }

    public boolean isMotorBlock() {
    }

    public boolean isMotorUp() {
    }

    public boolean isNotEnoughForce() {
        return (((int)(((Integer)this.get(0x20, 4, Integer.class)))) >>> 28 & 1) != 0;
    }

    public boolean isOutOfLimit() {
    }

    public boolean isPropellerCatapult() {
    }

    public boolean isQuickSpin() {
    }

    public boolean isShowNearGroundProtectTips() {
    }

    public boolean isSwaveWork() {
    }

    public boolean isVibrating() {
    }

    public boolean isVisionUsed() {
    }
}

