package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycStartHotPointMissionWithInfo extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CAMERA_DIR extends Enum {
        private static final CAMERA_DIR[] $VALUES;
        public static final enum CAMERA_DIR Backforwards_Hot_Point;
        public static final enum CAMERA_DIR Forwards_Hot_Point;
        public static final enum CAMERA_DIR INVERSE_DIR_AS_SPEED;
        public static final enum CAMERA_DIR Remote_Control;
        public static final enum CAMERA_DIR SAME_DIR_AS_SPEED;
        private int data;

        static {
        }

        private CAMERA_DIR(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CAMERA_DIR find(int v) {
        }

        public int value() {
        }

        public static CAMERA_DIR valueOf(String s) {
        }

        public static CAMERA_DIR[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ROTATION_DIR extends Enum {
        private static final ROTATION_DIR[] $VALUES;
        public static final enum ROTATION_DIR Anti_Clockwise;
        public static final enum ROTATION_DIR Clockwise;
        private int data;

        static {
        }

        private ROTATION_DIR(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ROTATION_DIR find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static ROTATION_DIR valueOf(String s) {
        }

        public static ROTATION_DIR[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TO_START_POINT_MODE extends Enum {
        private static final TO_START_POINT_MODE[] $VALUES;
        public static final enum TO_START_POINT_MODE Ease;
        public static final enum TO_START_POINT_MODE Initi;
        public static final enum TO_START_POINT_MODE North;
        public static final enum TO_START_POINT_MODE South;
        public static final enum TO_START_POINT_MODE West;
        private int data;

        static {
        }

        private TO_START_POINT_MODE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static TO_START_POINT_MODE find(int v) {
        }

        public int value() {
        }

        public static TO_START_POINT_MODE valueOf(String s) {
        }

        public static TO_START_POINT_MODE[] values() {
            return (TO_START_POINT_MODE[])TO_START_POINT_MODE.$VALUES.clone();
        }
    }

    private double altitude;
    private float angleSpeed;
    private CAMERA_DIR cameraDir;
    private static DataFlycStartHotPointMissionWithInfo instance;
    private double latitude;
    private double longitude;
    private double radious;
    private ROTATION_DIR rotationDir;
    private TO_START_POINT_MODE toStartPointMode;
    private byte version;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycStartHotPointMissionWithInfo getInstance() {
    }

    public float getMaxRadius() {
    }

    public int getResult() {
    }

    public void printResult() {
    }

    public DataFlycStartHotPointMissionWithInfo setAltitude(double f) {
    }

    public DataFlycStartHotPointMissionWithInfo setCameraDir(CAMERA_DIR dataFlycStartHotPointMissionWithInfo$CAMERA_DIR0) {
    }

    public DataFlycStartHotPointMissionWithInfo setLatitude(double f) {
        this.latitude = f;
        return this;
    }

    public DataFlycStartHotPointMissionWithInfo setLongitude(double f) {
    }

    public DataFlycStartHotPointMissionWithInfo setRadious(double f) {
        this.radious = f;
        return this;
    }

    public DataFlycStartHotPointMissionWithInfo setRotationDir(ROTATION_DIR dataFlycStartHotPointMissionWithInfo$ROTATION_DIR0) {
        this.rotationDir = dataFlycStartHotPointMissionWithInfo$ROTATION_DIR0;
        return this;
    }

    public DataFlycStartHotPointMissionWithInfo setToStartPointMode(TO_START_POINT_MODE dataFlycStartHotPointMissionWithInfo$TO_START_POINT_MODE0) {
    }

    public DataFlycStartHotPointMissionWithInfo setVelocity(float f) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

