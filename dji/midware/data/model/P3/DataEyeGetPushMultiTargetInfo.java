package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;
import java.util.List;

public class DataEyeGetPushMultiTargetInfo extends DJICommonDataBase {
    public static class BoundInfo {
        public float centerX;
        public float centerY;
        public float height;
        public float width;

    }

    public static class PositionInfo {
        public float alt;
        public double lat;
        public double lng;

    }

    public static class TargetInfo {
        public BoundInfo boundInfo;
        private int dataLength;
        public int id;
        public PositionInfo positionInfo;
        public int state;
        public int type;
        public VelocityInfo velocityInfo;

        static int access$000(TargetInfo dataEyeGetPushMultiTargetInfo$TargetInfo0) {
            return dataEyeGetPushMultiTargetInfo$TargetInfo0.dataLength;
        }

        static int access$002(TargetInfo dataEyeGetPushMultiTargetInfo$TargetInfo0, int v) {
        }
    }

    public static class VelocityInfo {
        public float east;
        public float north;
        public float up;

    }

    private static final float BOUND_UNIT;
    private static final int FIELD_TYPE_BOUND_BOX;
    private static final int FIELD_TYPE_END;
    private static final int FIELD_TYPE_POSITION;
    private static final int FIELD_TYPE_VELOCITY;
    public static final double GPS_LAT_UNIT;
    public static final double GPS_LNG_UNIT;
    private static final float SPEED_UNIT;
    private static final int TARGET_INFO_OFFSET;
    private static DataEyeGetPushMultiTargetInfo instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFcTimestamp() {
    }

    public static DataEyeGetPushMultiTargetInfo getInstance() {
    }

    public List getTargetInfoList() {
    }

    public int getVersion() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    private BoundInfo parseBoundInfo(int v, int v1) {
    }

    private TargetInfo parseInfo(int v, int v1) {
    }

    private PositionInfo parsePositionInfo(int v, int v1) {
    }

    private VelocityInfo parseVelocityInfo(int v, int v1) {
    }
}

