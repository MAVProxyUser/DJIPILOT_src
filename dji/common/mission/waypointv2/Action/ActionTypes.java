package dji.common.mission.waypointv2.Action;

public class ActionTypes {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ActionActuatorType extends Enum {
        private static final ActionActuatorType[] $VALUES;
        public static final enum ActionActuatorType AIRCRAFT_CONTROL;
        public static final enum ActionActuatorType CAMERA;
        public static final enum ActionActuatorType GIMBAL;
        public static final enum ActionActuatorType NAVIGATION;
        public static final enum ActionActuatorType PLAYLOAD;
        public static final enum ActionActuatorType SPRAY;
        public static final enum ActionActuatorType UNKNOWN;
        private int value;

        static {
        }

        private ActionActuatorType(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public boolean _equals(int v) {
        }

        public static ActionActuatorType find(int v) {
            ActionActuatorType actionTypes$ActionActuatorType0 = ActionActuatorType.UNKNOWN;
            for(int v1 = 0; v1 < ActionActuatorType.values().length; ++v1) {
                if(ActionActuatorType.values()[v1]._equals(v)) {
                    return ActionActuatorType.values()[v1];
                }
            }
            return actionTypes$ActionActuatorType0;
        }

        public int value() {
        }

        public static ActionActuatorType valueOf(String s) {
        }

        public static ActionActuatorType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ActionIntervalType extends Enum {
        private static final ActionIntervalType[] $VALUES;
        public static final enum ActionIntervalType DISTANCE;
        public static final enum ActionIntervalType TIME;
        public static final enum ActionIntervalType UNKNOWN;
        private int value;

        static {
            ActionIntervalType.TIME = new ActionIntervalType("TIME", 0, 1);
            ActionIntervalType.DISTANCE = new ActionIntervalType("DISTANCE", 1, 2);
            ActionIntervalType.UNKNOWN = new ActionIntervalType("UNKNOWN", 2, 0);
            ActionIntervalType.$VALUES = new ActionIntervalType[]{ActionIntervalType.TIME, ActionIntervalType.DISTANCE, ActionIntervalType.UNKNOWN};
        }

        private ActionIntervalType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ActionIntervalType find(int v) {
        }

        public int value() {
        }

        public static ActionIntervalType valueOf(String s) {
        }

        public static ActionIntervalType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ActionTriggerType extends Enum {
        private static final ActionTriggerType[] $VALUES;
        public static final enum ActionTriggerType ASSOCIATE;
        public static final enum ActionTriggerType COMPLEX_REACH_POINTS;
        public static final enum ActionTriggerType REACH_POINT;
        public static final enum ActionTriggerType SIMPLE_INTERVAL;
        public static final enum ActionTriggerType TRAJECTORY;
        public static final enum ActionTriggerType UNKNOWN;
        private int value;

        static {
        }

        private ActionTriggerType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ActionTriggerType find(int v) {
            ActionTriggerType actionTypes$ActionTriggerType0 = ActionTriggerType.UNKNOWN;
            for(int v1 = 0; v1 < ActionTriggerType.values().length; ++v1) {
                if(ActionTriggerType.values()[v1]._equals(v)) {
                    return ActionTriggerType.values()[v1];
                }
            }
            return actionTypes$ActionTriggerType0;
        }

        public int value() {
        }

        public static ActionTriggerType valueOf(String s) {
            return (ActionTriggerType)Enum.valueOf(ActionTriggerType.class, s);
        }

        public static ActionTriggerType[] values() {
            return (ActionTriggerType[])ActionTriggerType.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AircraftControlType extends Enum {
        private static final AircraftControlType[] $VALUES;
        public static final enum AircraftControlType ROTATE_YAW;
        public static final enum AircraftControlType START_STOP_FLY;
        public static final enum AircraftControlType UNKNOWN;
        private int value;

        static {
        }

        private AircraftControlType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static AircraftControlType find(int v) {
        }

        public int value() {
        }

        public static AircraftControlType valueOf(String s) {
            return (AircraftControlType)Enum.valueOf(AircraftControlType.class, s);
        }

        public static AircraftControlType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AssociatedTimingType extends Enum {
        private static final AssociatedTimingType[] $VALUES;
        public static final enum AssociatedTimingType AFTER_FINISHED;
        public static final enum AssociatedTimingType SIMULTANEOUSLY;
        public static final enum AssociatedTimingType UNKNOWN;
        private int value;

        static {
            AssociatedTimingType.SIMULTANEOUSLY = new AssociatedTimingType("SIMULTANEOUSLY", 0, 1);
            AssociatedTimingType.AFTER_FINISHED = new AssociatedTimingType("AFTER_FINISHED", 1, 2);
            AssociatedTimingType.UNKNOWN = new AssociatedTimingType("UNKNOWN", 2, 0);
            AssociatedTimingType.$VALUES = new AssociatedTimingType[]{AssociatedTimingType.SIMULTANEOUSLY, AssociatedTimingType.AFTER_FINISHED, AssociatedTimingType.UNKNOWN};
        }

        private AssociatedTimingType(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public boolean _equals(int v) {
        }

        public static AssociatedTimingType find(int v) {
            AssociatedTimingType actionTypes$AssociatedTimingType0 = AssociatedTimingType.UNKNOWN;
            for(int v1 = 0; v1 < AssociatedTimingType.values().length; ++v1) {
                if(AssociatedTimingType.values()[v1]._equals(v)) {
                    return AssociatedTimingType.values()[v1];
                }
            }
            return actionTypes$AssociatedTimingType0;
        }

        public int value() {
        }

        public static AssociatedTimingType valueOf(String s) {
        }

        public static AssociatedTimingType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraCustomNameType extends Enum {
        private static final CameraCustomNameType[] $VALUES;
        public static final enum CameraCustomNameType DIR;
        public static final enum CameraCustomNameType FILE;
        public static final enum CameraCustomNameType UNKNOWN;
        private int value;

        static {
        }

        private CameraCustomNameType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CameraCustomNameType find(int v) {
            CameraCustomNameType actionTypes$CameraCustomNameType0 = CameraCustomNameType.UNKNOWN;
            for(int v1 = 0; v1 < CameraCustomNameType.values().length; ++v1) {
                if(CameraCustomNameType.values()[v1]._equals(v)) {
                    return CameraCustomNameType.values()[v1];
                }
            }
            return actionTypes$CameraCustomNameType0;
        }

        public int value() {
        }

        public static CameraCustomNameType valueOf(String s) {
        }

        public static CameraCustomNameType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraOperationType extends Enum {
        private static final CameraOperationType[] $VALUES;
        public static final enum CameraOperationType CUSTOM_NAME;
        public static final enum CameraOperationType FOCUS;
        public static final enum CameraOperationType SHOOT_SINGLE_PHOTO;
        public static final enum CameraOperationType START_RECORD_VIDEO;
        public static final enum CameraOperationType STOP_RECORD_VIDEO;
        public static final enum CameraOperationType UNKNOWN;
        public static final enum CameraOperationType ZOOM;
        private int value;

        static {
        }

        private CameraOperationType(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public boolean _equals(int v) {
        }

        public static CameraOperationType find(int v) {
        }

        public int value() {
        }

        public static CameraOperationType valueOf(String s) {
        }

        public static CameraOperationType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GimbalOperationType extends Enum {
        private static final GimbalOperationType[] $VALUES;
        public static final enum GimbalOperationType AIRCRAFT_CONTROL_GIMBAL;
        public static final enum GimbalOperationType ROTATE_GIMBAL;
        public static final enum GimbalOperationType UNKNOWN;
        private int value;

        static {
        }

        private GimbalOperationType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static GimbalOperationType find(int v) {
            GimbalOperationType actionTypes$GimbalOperationType0 = GimbalOperationType.UNKNOWN;
            for(int v1 = 0; v1 < GimbalOperationType.values().length; ++v1) {
                if(GimbalOperationType.values()[v1]._equals(v)) {
                    return GimbalOperationType.values()[v1];
                }
            }
            return actionTypes$GimbalOperationType0;
        }

        public int value() {
        }

        public static GimbalOperationType valueOf(String s) {
        }

        public static GimbalOperationType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NavigationType extends Enum {
        private static final NavigationType[] $VALUES;
        public static final enum NavigationType ACCURATE_SHOOT_PHOTO;
        public static final enum NavigationType UNKNOWN;
        private int value;

        static {
        }

        private NavigationType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static NavigationType find(int v) {
        }

        public int value() {
            return this.value;
        }

        public static NavigationType valueOf(String s) {
        }

        public static NavigationType[] values() {
            return (NavigationType[])NavigationType.$VALUES.clone();
        }
    }

}

