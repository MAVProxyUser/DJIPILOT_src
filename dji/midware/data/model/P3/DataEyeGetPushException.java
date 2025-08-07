package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class DataEyeGetPushException extends DJICommonDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AdvanceGoHomeState extends Enum {
        private static final AdvanceGoHomeState[] $VALUES;
        public static final enum AdvanceGoHomeState EXECUTING_GO_HOME;
        public static final enum AdvanceGoHomeState HOVERING_AT_SAFE_POINT;
        public static final enum AdvanceGoHomeState NO_ACTION;
        public static final enum AdvanceGoHomeState OTHER;
        public static final enum AdvanceGoHomeState PLANING;
        public static final enum AdvanceGoHomeState TURNING_YAW;
        private int data;
        private static volatile AdvanceGoHomeState[] sValues;

        static {
        }

        private AdvanceGoHomeState(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static AdvanceGoHomeState find(int v) {
        }

        public int value() {
        }

        public static AdvanceGoHomeState valueOf(String s) {
        }

        public static AdvanceGoHomeState[] values() {
            return (AdvanceGoHomeState[])AdvanceGoHomeState.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AdvanceGoHomeStrategy extends Enum {
        private static final AdvanceGoHomeStrategy[] $VALUES;
        public static final enum AdvanceGoHomeStrategy EXPLORE_STRATEGY;
        public static final enum AdvanceGoHomeStrategy NO_STRATEGY;
        public static final enum AdvanceGoHomeStrategy OTHER;
        public static final enum AdvanceGoHomeStrategy SAFE_STRATEGY;
        private int data;
        private static volatile AdvanceGoHomeStrategy[] sValues;

        static {
            AdvanceGoHomeStrategy.NO_STRATEGY = new AdvanceGoHomeStrategy("NO_STRATEGY", 0, 0);
            AdvanceGoHomeStrategy.SAFE_STRATEGY = new AdvanceGoHomeStrategy("SAFE_STRATEGY", 1, 1);
            AdvanceGoHomeStrategy.EXPLORE_STRATEGY = new AdvanceGoHomeStrategy("EXPLORE_STRATEGY", 2, 2);
            AdvanceGoHomeStrategy.OTHER = new AdvanceGoHomeStrategy("OTHER", 3, 100);
            AdvanceGoHomeStrategy.$VALUES = new AdvanceGoHomeStrategy[]{AdvanceGoHomeStrategy.NO_STRATEGY, AdvanceGoHomeStrategy.SAFE_STRATEGY, AdvanceGoHomeStrategy.EXPLORE_STRATEGY, AdvanceGoHomeStrategy.OTHER};
            AdvanceGoHomeStrategy.sValues = null;
        }

        private AdvanceGoHomeStrategy(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static AdvanceGoHomeStrategy find(int v) {
        }

        public int value() {
        }

        public static AdvanceGoHomeStrategy valueOf(String s) {
        }

        public static AdvanceGoHomeStrategy[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AircraftVisionStatus extends Enum {
        private static final AircraftVisionStatus[] $VALUES;
        public static final enum AircraftVisionStatus ADVANCE_HOMING;
        public static final enum AircraftVisionStatus NONE;
        public static final enum AircraftVisionStatus OTHER;
        public static final enum AircraftVisionStatus POINTING_CONTROL;
        public static final enum AircraftVisionStatus PRECISE_LANDING;
        public static final enum AircraftVisionStatus TRACKING_CONTROL;
        private int data;
        private static volatile AircraftVisionStatus[] sValues;

        static {
        }

        private AircraftVisionStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static AircraftVisionStatus find(int v) {
        }

        public int value() {
        }

        public static AircraftVisionStatus valueOf(String s) {
        }

        public static AircraftVisionStatus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PreciseLandingState extends Enum {
        private static final PreciseLandingState[] $VALUES;
        public static final enum PreciseLandingState LANDING;
        public static final enum PreciseLandingState NO_ACTION;
        public static final enum PreciseLandingState OTHER;
        public static final enum PreciseLandingState TURNING_YAW;
        private int data;
        private static volatile PreciseLandingState[] sValues;

        static {
            PreciseLandingState.NO_ACTION = new PreciseLandingState("NO_ACTION", 0, 0);
            PreciseLandingState.TURNING_YAW = new PreciseLandingState("TURNING_YAW", 1, 1);
            PreciseLandingState.LANDING = new PreciseLandingState("LANDING", 2, 2);
            PreciseLandingState.OTHER = new PreciseLandingState("OTHER", 3, 100);
            PreciseLandingState.$VALUES = new PreciseLandingState[]{PreciseLandingState.NO_ACTION, PreciseLandingState.TURNING_YAW, PreciseLandingState.LANDING, PreciseLandingState.OTHER};
            PreciseLandingState.sValues = null;
        }

        private PreciseLandingState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static PreciseLandingState find(int v) {
        }

        public int value() {
        }

        public static PreciseLandingState valueOf(String s) {
        }

        public static PreciseLandingState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TrackExceptionStatus extends Enum {
        private static final TrackExceptionStatus[] $VALUES;
        public static final enum TrackExceptionStatus APPCONN_TIMEOUT;
        public static final enum TrackExceptionStatus APP_STOP;
        public static final enum TrackExceptionStatus EXIT_BYSELF;
        public static final enum TrackExceptionStatus INVALID_SPEED;
        public static final enum TrackExceptionStatus LOST_CONTROL;
        public static final enum TrackExceptionStatus LOST_TIMEOUT;
        public static final enum TrackExceptionStatus LOW_FRAME;
        public static final enum TrackExceptionStatus NFZ;
        public static final enum TrackExceptionStatus NONE_IMAGE;
        public static final enum TrackExceptionStatus NORMAL;
        public static final enum TrackExceptionStatus NO_DETECT;
        public static final enum TrackExceptionStatus OTHER;
        public static final enum TrackExceptionStatus PITCH_LOW;
        public static final enum TrackExceptionStatus RCCONN_TIMEOUT;
        public static final enum TrackExceptionStatus TOO_LARGE;
        public static final enum TrackExceptionStatus TOO_SMALL;
        private int data;
        private static volatile TrackExceptionStatus[] sValues;

        static {
        }

        private TrackExceptionStatus(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static TrackExceptionStatus find(int v) {
            if(TrackExceptionStatus.sValues == null) {
                TrackExceptionStatus.sValues = TrackExceptionStatus.values();
            }
            TrackExceptionStatus dataEyeGetPushException$TrackExceptionStatus0 = TrackExceptionStatus.NORMAL;
            for(int v1 = 0; v1 < TrackExceptionStatus.sValues.length; ++v1) {
                if(TrackExceptionStatus.sValues[v1]._equals(v)) {
                    return TrackExceptionStatus.sValues[v1];
                }
            }
            return dataEyeGetPushException$TrackExceptionStatus0;
        }

        public int value() {
        }

        public static TrackExceptionStatus valueOf(String s) {
        }

        public static TrackExceptionStatus[] values() {
        }
    }

    private static DataEyeGetPushException instance;

    static {
    }

    public boolean brakedByCollision() {
    }

    public boolean brakedByCollisionInTracking() {
    }

    public boolean cantDetour() {
    }

    public boolean cantDetourInTracking() {
        return (((int)(((Integer)this.get(5, 1, Integer.class)))) & 2) != 0;
    }

    public boolean detourDownInTracking() {
    }

    public boolean detourLeft() {
    }

    public boolean detourLeftInTracking() {
    }

    public boolean detourRight() {
    }

    public boolean detourRightInTracking() {
    }

    public boolean detourUp() {
    }

    public boolean detourUpInTracking() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public AdvanceGoHomeState getAdvanceGoHomeState() {
    }

    public AdvanceGoHomeStrategy getAdvanceGoHomeStrategy() {
    }

    public static DataEyeGetPushException getInstance() {
    }

    public PreciseLandingState getPreciseLandingState() {
        return PreciseLandingState.find((((int)(((Integer)this.get(6, 2, Integer.class)))) & 6) >> 1);
    }

    public TrackExceptionStatus getTrackStatus() {
        return TrackExceptionStatus.find(((int)(((Integer)this.get(4, 1, Integer.class)))) & 15);
    }

    public AircraftVisionStatus getVisionStatus() {
    }

    public long getVisionVersion() {
    }

    public long getWM230Version() {
    }

    public boolean isAPPDisconnect() {
        return (((int)(((Integer)this.get(0, 3, Integer.class)))) & 0x20000) != 0;
    }

    public boolean isAdjustingPreciseLanding() {
    }

    public boolean isAircraftGpsAbnormal() {
    }

    public boolean isAvoidOkInTracking() {
    }

    public boolean isDeceleratingInTracking() {
    }

    public boolean isDisparityPackLost() {
    }

    public boolean isEffectedByObstacle() {
    }

    public boolean isExecutingPreciseLanding() {
    }

    public boolean isFaceDetectEnable() {
        return (((int)(((Integer)this.get(3, 1, Integer.class)))) & 16) != 0;
    }

    public boolean isFronImageOverExposure() {
    }

    public boolean isFronImageUnderExposure() {
        return (((int)(((Integer)this.get(0, 3, Integer.class)))) & 0x200) != 0;
    }

    public boolean isFrontImageDiff() {
        return (((int)(((Integer)this.get(0, 3, Integer.class)))) & 0x400) != 0;
    }

    public boolean isFrontSensorDemarkAbnormal() {
    }

    public boolean isFrontVisoinError() {
    }

    public boolean isFusionDataAbnormal() {
    }

    public boolean isGPSError() {
    }

    public boolean isGimbalPackLost() {
    }

    public boolean isGpsTrackingEnable() {
        return (((int)(((Integer)this.get(3, 1, Integer.class)))) & 0x40) != 0;
    }

    public boolean isGpsTrackingFlusionAbnormal() {
    }

    public boolean isIMUPackLost() {
    }

    public boolean isInAdvanceHoming() {
    }

    public boolean isInDraw() {
    }

    public boolean isInFrobidFlyZone() {
    }

    public boolean isInLowFlying() {
    }

    public boolean isInNonFlyZone() {
    }

    public boolean isInPointing() {
    }

    public boolean isInPreciseLanding() {
    }

    public boolean isInTapFly() {
    }

    public boolean isInTracking() {
    }

    public boolean isMovingObjectDetectEnable() {
    }

    public boolean isMultiQuickShotEnabled() {
        return (((int)(((Integer)this.get(13, 1, Integer.class)))) & 2) != 0;
    }

    public boolean isMultiTrackingEnabled() {
    }

    public boolean isNearNonFlyZone() {
    }

    public boolean isNonFlying() {
        return (((int)(((Integer)this.get(0, 3, Integer.class)))) & 0x1000) != 0;
    }

    public boolean isOutOfControl() {
        return (((int)(((Integer)this.get(0, 3, Integer.class)))) & 0x40000) != 0;
    }

    public boolean isOutOfRange() {
    }

    public boolean isPhoneGpsAbnormal() {
        return (((int)(((Integer)this.get(4, 1, Integer.class)))) & 0x20) != 0;
    }

    public boolean isPoi2Enabled() {
    }

    public boolean isPointSystemAbnormal() {
    }

    public boolean isQuickMovieExecuting() {
        return (((int)(((Integer)this.get(4, 1, Integer.class)))) & 0x80) != 0;
    }

    public boolean isRCDisconnect() {
    }

    public boolean isRCPackLost() {
    }

    public boolean isReachDistanceLimit() {
    }

    public boolean isReachHeightLimit() {
    }

    public boolean isRunningDelay() {
    }

    public boolean isStickAdd() {
    }

    public boolean isTimeLapseEnabled() {
    }

    public boolean isTrackSystemAbnormal() {
    }

    public boolean isTripodFolded() {
        return (((int)(((Integer)this.get(0, 3, Integer.class)))) & 0x4000) != 0;
    }

    public boolean isUserQuickPullPitch() {
    }

    public boolean isUserTapStop() {
        return (((int)(((Integer)this.get(0, 3, Integer.class)))) & 0x2000) != 0;
    }

    public boolean isVisualDataAbnormal() {
    }

    public boolean rcNotInFMode() {
    }

    public boolean supportHomingSenseGH() {
    }
}

