package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushTrackStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TargetAction extends Enum {
        private static final TargetAction[] $VALUES;
        public static final enum TargetAction JUMP;
        public static final enum TargetAction Non;
        public static final enum TargetAction OTHER;
        private final int data;

        static {
        }

        private TargetAction(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TargetAction find(int v) {
        }

        public int value() {
        }

        public static TargetAction valueOf(String s) {
        }

        public static TargetAction[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TargetObjType extends Enum {
        private static final TargetObjType[] $VALUES;
        public static final enum TargetObjType ANIMAL;
        public static final enum TargetObjType BIKE;
        public static final enum TargetObjType BOAT;
        public static final enum TargetObjType CAR;
        public static final enum TargetObjType HOT_POINT;
        public static final enum TargetObjType OTHER;
        public static final enum TargetObjType PERSON;
        public static final enum TargetObjType UNKNOWN;
        public static final enum TargetObjType VAN;
        private final int data;

        static {
        }

        private TargetObjType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TargetObjType find(int v) {
            TargetObjType dataEyeGetPushTrackStatus$TargetObjType0 = TargetObjType.UNKNOWN;
            TargetObjType[] arr_dataEyeGetPushTrackStatus$TargetObjType = TargetObjType.values();
            for(int v1 = 0; v1 < arr_dataEyeGetPushTrackStatus$TargetObjType.length; ++v1) {
                TargetObjType dataEyeGetPushTrackStatus$TargetObjType1 = arr_dataEyeGetPushTrackStatus$TargetObjType[v1];
                if(dataEyeGetPushTrackStatus$TargetObjType1._equals(v)) {
                    return dataEyeGetPushTrackStatus$TargetObjType1;
                }
            }
            return dataEyeGetPushTrackStatus$TargetObjType0;
        }

        public int value() {
        }

        public static TargetObjType valueOf(String s) {
        }

        public static TargetObjType[] values() {
            return (TargetObjType[])TargetObjType.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TrackException extends Enum {
        private static final TrackException[] $VALUES;
        public static final enum TrackException APP_HALT;
        public static final enum TrackException APP_STOP;
        public static final enum TrackException AUTHORITY_LOW_BATTERY;
        public static final enum TrackException AUTHORITY_MISSION_CONFLICT;
        public static final enum TrackException AUTHORITY_UNKNOWN_FC_ERROR;
        public static final enum TrackException DRONE_TOO_HIGH;
        public static final enum TrackException DRONE_TOO_LOW;
        public static final enum TrackException EXIT_BYSELF;
        public static final enum TrackException LIMIT;
        public static final enum TrackException LOST_APP;
        public static final enum TrackException LOST_CONTROL;
        public static final enum TrackException LOST_RC;
        public static final enum TrackException LOW_DETECT;
        public static final enum TrackException LOW_FPS;
        public static final enum TrackException NONE;
        public static final enum TrackException NO_FEATURE;
        public static final enum TrackException NO_IMAGE_INPUT;
        public static final enum TrackException NO_VELOCITY;
        public static final enum TrackException OBSTACLE;
        public static final enum TrackException OTHER;
        public static final enum TrackException PITCH_LOW;
        public static final enum TrackException QUICK_MOVIE_FINISH_NORMALLY;
        public static final enum TrackException QUICK_MOVIE_STOP_BY_USER;
        public static final enum TrackException RADAR_FAILED;
        public static final enum TrackException RC_HALT;
        public static final enum TrackException SELFIE_UNABLE_TO_GET_DISTANCE;
        public static final enum TrackException SHAKE;
        public static final enum TrackException TIMEOUT;
        public static final enum TrackException TOO_CLOSE;
        public static final enum TrackException TOO_FAR;
        public static final enum TrackException TOO_HIGH;
        public static final enum TrackException TOO_LARGE;
        public static final enum TrackException TOO_SMALL;
        private int data;

        static {
        }

        private TrackException(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TrackException find(int v) {
        }

        public int value() {
        }

        public static TrackException valueOf(String s) {
        }

        public static TrackException[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TrackMode extends Enum {
        private static final TrackMode[] $VALUES;
        public static final enum TrackMode CONFIRM;
        public static final enum TrackMode DETECT_AFTER_LOST;
        public static final enum TrackMode LOST;
        public static final enum TrackMode NORMAL;
        public static final enum TrackMode OTHER;
        public static final enum TrackMode PERSON;
        public static final enum TrackMode TRACKING;
        public static final enum TrackMode WEAK;
        private int data;

        static {
        }

        private TrackMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TrackMode find(int v) {
        }

        public int value() {
        }

        public static TrackMode valueOf(String s) {
            return (TrackMode)Enum.valueOf(TrackMode.class, s);
        }

        public static TrackMode[] values() {
        }
    }

    private static DataEyeGetPushTrackStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getCenterX() {
    }

    public float getCenterY() {
    }

    public int getCurrentTrackingMaximumSpeed() {
    }

    public TrackException getException() {
    }

    public float getHeight() {
    }

    public static DataEyeGetPushTrackStatus getInstance() {
    }

    public TrackMode getRectMode() {
        return TrackMode.find(((Integer)this.get(0, 1, Integer.class)).intValue());
    }

    public short getSessionId() {
    }

    public TargetAction getTargetAction() {
    }

    public TargetObjType getTargetType() {
    }

    public TrackingMode getTrackingMode() {
    }

    public int getTrackingSpeedThreshold() {
    }

    public float getWidth() {
    }

    public boolean isGpsUsed() {
    }

    public boolean isHeadLock() {
    }

    public boolean isHumanTarget() {
    }

    public boolean isSpotLight() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

