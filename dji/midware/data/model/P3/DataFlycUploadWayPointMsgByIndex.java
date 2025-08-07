package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataFlycUploadWayPointMsgByIndex extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ACTION extends Enum {
        private static final ACTION[] $VALUES;
        public static final enum ACTION WP_ACTION_CAMERA_FOCUS;
        public static final enum ACTION WP_ACTION_CAMERA_ZOOM;
        public static final enum ACTION WP_ACTION_CRAFT_YAW;
        public static final enum ACTION WP_ACTION_CRAFT_YAW_DELTA;
        public static final enum ACTION WP_ACTION_FINE_TUNE_GIMBAL_PITCH;
        public static final enum ACTION WP_ACTION_GIMBAL_PITCH;
        public static final enum ACTION WP_ACTION_PICTURES_GROUP;
        public static final enum ACTION WP_ACTION_RC_LOCK;
        public static final enum ACTION WP_ACTION_RESET_GIMBAL_YAW;
        public static final enum ACTION WP_ACTION_SIMPLE_SHOT;
        public static final enum ACTION WP_ACTION_STAY;
        public static final enum ACTION WP_ACTION_VIDEO_START;
        public static final enum ACTION WP_ACTION_VIDEO_STOP;
        private int data;

        static {
            ACTION.WP_ACTION_STAY = new ACTION("WP_ACTION_STAY", 0, 0);
            ACTION.WP_ACTION_SIMPLE_SHOT = new ACTION("WP_ACTION_SIMPLE_SHOT", 1, 1);
            ACTION.WP_ACTION_VIDEO_START = new ACTION("WP_ACTION_VIDEO_START", 2, 2);
            ACTION.WP_ACTION_VIDEO_STOP = new ACTION("WP_ACTION_VIDEO_STOP", 3, 3);
            ACTION.WP_ACTION_CRAFT_YAW = new ACTION("WP_ACTION_CRAFT_YAW", 4, 4);
            ACTION.WP_ACTION_GIMBAL_PITCH = new ACTION("WP_ACTION_GIMBAL_PITCH", 5, 5);
            ACTION.WP_ACTION_CRAFT_YAW_DELTA = new ACTION("WP_ACTION_CRAFT_YAW_DELTA", 6, 6);
            ACTION.WP_ACTION_CAMERA_ZOOM = new ACTION("WP_ACTION_CAMERA_ZOOM", 7, 7);
            ACTION.WP_ACTION_CAMERA_FOCUS = new ACTION("WP_ACTION_CAMERA_FOCUS", 8, 8);
            ACTION.WP_ACTION_PICTURES_GROUP = new ACTION("WP_ACTION_PICTURES_GROUP", 9, 11);
            ACTION.WP_ACTION_RC_LOCK = new ACTION("WP_ACTION_RC_LOCK", 10, 12);
            ACTION.WP_ACTION_FINE_TUNE_GIMBAL_PITCH = new ACTION("WP_ACTION_FINE_TUNE_GIMBAL_PITCH", 11, 16);
            ACTION.WP_ACTION_RESET_GIMBAL_YAW = new ACTION("WP_ACTION_RESET_GIMBAL_YAW", 12, 17);
            ACTION.$VALUES = new ACTION[]{ACTION.WP_ACTION_STAY, ACTION.WP_ACTION_SIMPLE_SHOT, ACTION.WP_ACTION_VIDEO_START, ACTION.WP_ACTION_VIDEO_STOP, ACTION.WP_ACTION_CRAFT_YAW, ACTION.WP_ACTION_GIMBAL_PITCH, ACTION.WP_ACTION_CRAFT_YAW_DELTA, ACTION.WP_ACTION_CAMERA_ZOOM, ACTION.WP_ACTION_CAMERA_FOCUS, ACTION.WP_ACTION_PICTURES_GROUP, ACTION.WP_ACTION_RC_LOCK, ACTION.WP_ACTION_FINE_TUNE_GIMBAL_PITCH, ACTION.WP_ACTION_RESET_GIMBAL_YAW};
        }

        private ACTION(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ACTION find(int v) {
        }

        public int value() {
        }

        public static ACTION valueOf(String s) {
        }

        public static ACTION[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TURNMODE extends Enum {
        private static final TURNMODE[] $VALUES;
        public static final enum TURNMODE ANTI_CLOSEWISE;
        public static final enum TURNMODE CLOCKWISE;
        private int data;

        static {
        }

        private TURNMODE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TURNMODE find(int v) {
        }

        public int value() {
        }

        public static TURNMODE valueOf(String s) {
        }

        public static TURNMODE[] values() {
            return (TURNMODE[])TURNMODE.$VALUES.clone();
        }
    }

    private ArrayList actionList;
    private int actionNum;
    private int actionRepeat;
    private int actionTimeTimit;
    private float altitude;
    private int cameraActionInterval;
    private int cameraActionType;
    private float dampingDis;
    private boolean hasAction;
    private boolean hasSpeed;
    private int index;
    private static DataFlycUploadWayPointMsgByIndex instance;
    private double latitude;
    private double longitude;
    private ArrayList paramsList;
    private short tgtPitch;
    private short tgtYaw;
    private TURNMODE turnMode;
    private int wpSpeed;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycUploadWayPointMsgByIndex getInstance() {
    }

    public int getResult() {
    }

    public byte[] getSendDataForRecord() {
    }

    public DataFlycUploadWayPointMsgByIndex isHasSpeed(boolean z) {
    }

    public DataFlycUploadWayPointMsgByIndex setActionList(ArrayList arrayList0) {
        this.actionList = arrayList0;
        return this;
    }

    public DataFlycUploadWayPointMsgByIndex setActionNum(int v) {
    }

    public DataFlycUploadWayPointMsgByIndex setActionRepeat(int v) {
    }

    public DataFlycUploadWayPointMsgByIndex setActionTimeTimit(short v) {
    }

    public DataFlycUploadWayPointMsgByIndex setAltitude(float f) {
    }

    public DataFlycUploadWayPointMsgByIndex setCameraActionInterval(int v) {
        this.cameraActionInterval = v;
        return this;
    }

    public DataFlycUploadWayPointMsgByIndex setCameraActionType(int v) {
    }

    public DataFlycUploadWayPointMsgByIndex setDampingDis(float f) {
    }

    public DataFlycUploadWayPointMsgByIndex setHasAction(boolean z) {
        this.hasAction = z;
        return this;
    }

    public DataFlycUploadWayPointMsgByIndex setIndex(int v) {
        this.index = v;
        return this;
    }

    public DataFlycUploadWayPointMsgByIndex setLatitude(double f) {
    }

    public DataFlycUploadWayPointMsgByIndex setLongtitude(double f) {
    }

    public DataFlycUploadWayPointMsgByIndex setParamsList(ArrayList arrayList0) {
    }

    public DataFlycUploadWayPointMsgByIndex setTgtPitch(short v) {
    }

    public DataFlycUploadWayPointMsgByIndex setTgtYaw(short v) {
    }

    public DataFlycUploadWayPointMsgByIndex setTurnMode(TURNMODE dataFlycUploadWayPointMsgByIndex$TURNMODE0) {
        this.turnMode = dataFlycUploadWayPointMsgByIndex$TURNMODE0;
        return this;
    }

    public DataFlycUploadWayPointMsgByIndex setWpSpeed(int v) {
        this.wpSpeed = v;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

