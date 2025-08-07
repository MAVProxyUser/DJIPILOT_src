package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycUploadWayPointMissionMsg extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ACTION_ON_RC_LOST extends Enum {
        private static final ACTION_ON_RC_LOST[] $VALUES;
        public static final enum ACTION_ON_RC_LOST CONTINUE_WP;
        public static final enum ACTION_ON_RC_LOST EXIT_WP;
        private int data;

        static {
        }

        private ACTION_ON_RC_LOST(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ACTION_ON_RC_LOST find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static ACTION_ON_RC_LOST valueOf(String s) {
        }

        public static ACTION_ON_RC_LOST[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FINISH_ACTION extends Enum {
        private static final FINISH_ACTION[] $VALUES;
        public static final enum FINISH_ACTION BACK_TO_FIRST_WAY_POINT;
        public static final enum FINISH_ACTION GOHOME;
        public static final enum FINISH_ACTION LAND;
        public static final enum FINISH_ACTION NONE;
        public static final enum FINISH_ACTION NO_LIMIT;
        private int data;

        static {
        }

        private FINISH_ACTION(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FINISH_ACTION find(int v) {
            FINISH_ACTION dataFlycUploadWayPointMissionMsg$FINISH_ACTION0 = FINISH_ACTION.NONE;
            for(int v1 = 0; v1 < FINISH_ACTION.values().length; ++v1) {
                if(FINISH_ACTION.values()[v1]._equals(v)) {
                    return FINISH_ACTION.values()[v1];
                }
            }
            return dataFlycUploadWayPointMissionMsg$FINISH_ACTION0;
        }

        public int value() {
            return this.data;
        }

        public static FINISH_ACTION valueOf(String s) {
        }

        public static FINISH_ACTION[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GIMBAL_PITCH_MODE extends Enum {
        private static final GIMBAL_PITCH_MODE[] $VALUES;
        public static final enum GIMBAL_PITCH_MODE PITCH_ELEVATION_OPTI;
        public static final enum GIMBAL_PITCH_MODE PITCH_FREE;
        public static final enum GIMBAL_PITCH_MODE PITCH_SMOOTH;
        private int data;

        static {
        }

        private GIMBAL_PITCH_MODE(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static GIMBAL_PITCH_MODE find(int v) {
            GIMBAL_PITCH_MODE dataFlycUploadWayPointMissionMsg$GIMBAL_PITCH_MODE0 = GIMBAL_PITCH_MODE.PITCH_SMOOTH;
            for(int v1 = 0; v1 < GIMBAL_PITCH_MODE.values().length; ++v1) {
                if(GIMBAL_PITCH_MODE.values()[v1]._equals(v)) {
                    return GIMBAL_PITCH_MODE.values()[v1];
                }
            }
            return dataFlycUploadWayPointMissionMsg$GIMBAL_PITCH_MODE0;
        }

        public int value() {
        }

        public static GIMBAL_PITCH_MODE valueOf(String s) {
        }

        public static GIMBAL_PITCH_MODE[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GOTO_FIRST_POINT_ACTION extends Enum {
        private static final GOTO_FIRST_POINT_ACTION[] $VALUES;
        public static final enum GOTO_FIRST_POINT_ACTION MAX_HEIGHT;
        public static final enum GOTO_FIRST_POINT_ACTION POINT_TO_POINT;
        private int data;

        static {
        }

        private GOTO_FIRST_POINT_ACTION(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static GOTO_FIRST_POINT_ACTION find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static GOTO_FIRST_POINT_ACTION valueOf(String s) {
        }

        public static GOTO_FIRST_POINT_ACTION[] values() {
            return (GOTO_FIRST_POINT_ACTION[])GOTO_FIRST_POINT_ACTION.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TRACE_MODE extends Enum {
        private static final TRACE_MODE[] $VALUES;
        public static final enum TRACE_MODE EXEC_MESSION;
        public static final enum TRACE_MODE SMOOTH_PATH;
        private int data;

        static {
        }

        private TRACE_MODE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static TRACE_MODE find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static TRACE_MODE valueOf(String s) {
        }

        public static TRACE_MODE[] values() {
            return (TRACE_MODE[])TRACE_MODE.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class YAW_MODE extends Enum {
        private static final YAW_MODE[] $VALUES;
        public static final enum YAW_MODE AUTO_COURSE;
        public static final enum YAW_MODE FREE_COURSE;
        public static final enum YAW_MODE HP_MODE;
        public static final enum YAW_MODE PATH_COURSE;
        public static final enum YAW_MODE REMOTE_CONTROL;
        private int data;

        static {
        }

        private YAW_MODE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static YAW_MODE find(int v) {
        }

        public int value() {
        }

        public static YAW_MODE valueOf(String s) {
        }

        public static YAW_MODE[] values() {
        }
    }

    private ACTION_ON_RC_LOST actionOnRCLost;
    private float cmdSpeed;
    private FINISH_ACTION finishAction;
    private GIMBAL_PITCH_MODE gimbalPitchMode;
    private GOTO_FIRST_POINT_ACTION gotoFirstFlag;
    private double hpHeight;
    private double hpLat;
    private double hpLng;
    private float idleSpeed;
    private static DataFlycUploadWayPointMissionMsg instance;
    private int missionID;
    private int repeatNum;
    private TRACE_MODE traceMode;
    private int wayPointsCount;
    private YAW_MODE yawMode;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycUploadWayPointMissionMsg getInstance() {
        DataFlycUploadWayPointMissionMsg dataFlycUploadWayPointMissionMsg0;
        Class class0 = DataFlycUploadWayPointMissionMsg.class;
        synchronized(class0) {
            if(DataFlycUploadWayPointMissionMsg.instance == null) {
                DataFlycUploadWayPointMissionMsg.instance = new DataFlycUploadWayPointMissionMsg();
            }
            dataFlycUploadWayPointMissionMsg0 = DataFlycUploadWayPointMissionMsg.instance;
        }
        return dataFlycUploadWayPointMissionMsg0;
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public byte[] getSendDataForRecord() {
    }

    public DataFlycUploadWayPointMissionMsg seGimbalPitchMode(GIMBAL_PITCH_MODE dataFlycUploadWayPointMissionMsg$GIMBAL_PITCH_MODE0) {
    }

    public DataFlycUploadWayPointMissionMsg seGotoFirstFlag(GOTO_FIRST_POINT_ACTION dataFlycUploadWayPointMissionMsg$GOTO_FIRST_POINT_ACTION0) {
    }

    public DataFlycUploadWayPointMissionMsg seHPHeight(double f) {
    }

    public DataFlycUploadWayPointMissionMsg seHPLat(double f) {
        this.hpLat = f;
        return this;
    }

    public DataFlycUploadWayPointMissionMsg seHPLng(double f) {
    }

    public DataFlycUploadWayPointMissionMsg setActionOnRCLost(ACTION_ON_RC_LOST dataFlycUploadWayPointMissionMsg$ACTION_ON_RC_LOST0) {
    }

    public DataFlycUploadWayPointMissionMsg setCmdSpeed(float f) {
        this.cmdSpeed = f;
        return this;
    }

    public DataFlycUploadWayPointMissionMsg setFinishAction(FINISH_ACTION dataFlycUploadWayPointMissionMsg$FINISH_ACTION0) {
    }

    public DataFlycUploadWayPointMissionMsg setIdleSpeed(float f) {
        this.idleSpeed = f;
        return this;
    }

    public DataFlycUploadWayPointMissionMsg setMissionID(int v) {
    }

    public DataFlycUploadWayPointMissionMsg setRepeatNum(int v) {
    }

    public DataFlycUploadWayPointMissionMsg setTraceMOde(TRACE_MODE dataFlycUploadWayPointMissionMsg$TRACE_MODE0) {
        this.traceMode = dataFlycUploadWayPointMissionMsg$TRACE_MODE0;
        return this;
    }

    public DataFlycUploadWayPointMissionMsg setWayPointCount(int v) {
        this.wayPointsCount = v;
        return this;
    }

    public DataFlycUploadWayPointMissionMsg setYawMode(YAW_MODE dataFlycUploadWayPointMissionMsg$YAW_MODE0) {
        this.yawMode = dataFlycUploadWayPointMissionMsg$YAW_MODE0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

