package dji.common.mission.waypointv2;

public class WaypointV2MissionTypes {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MissionFinishedAction extends Enum {
        private static final MissionFinishedAction[] $VALUES;
        public static final enum MissionFinishedAction AUTO_LAND;
        public static final enum MissionFinishedAction CONTINUE_UNTIL_STOP;
        public static final enum MissionFinishedAction GO_FIRST_WAYPOINT;
        public static final enum MissionFinishedAction GO_HOME;
        public static final enum MissionFinishedAction NO_ACTION;
        private int value;

        static {
            MissionFinishedAction.NO_ACTION = new MissionFinishedAction("NO_ACTION", 0, 0);
            MissionFinishedAction.GO_HOME = new MissionFinishedAction("GO_HOME", 1, 1);
            MissionFinishedAction.AUTO_LAND = new MissionFinishedAction("AUTO_LAND", 2, 2);
            MissionFinishedAction.GO_FIRST_WAYPOINT = new MissionFinishedAction("GO_FIRST_WAYPOINT", 3, 3);
            MissionFinishedAction.CONTINUE_UNTIL_STOP = new MissionFinishedAction("CONTINUE_UNTIL_STOP", 4, 4);
            MissionFinishedAction.$VALUES = new MissionFinishedAction[]{MissionFinishedAction.NO_ACTION, MissionFinishedAction.GO_HOME, MissionFinishedAction.AUTO_LAND, MissionFinishedAction.GO_FIRST_WAYPOINT, MissionFinishedAction.CONTINUE_UNTIL_STOP};
        }

        private MissionFinishedAction(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static MissionFinishedAction find(int v) {
        }

        public int value() {
        }

        public static MissionFinishedAction valueOf(String s) {
        }

        public static MissionFinishedAction[] values() {
            return (MissionFinishedAction[])MissionFinishedAction.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MissionGotoWaypointMode extends Enum {
        private static final MissionGotoWaypointMode[] $VALUES;
        public static final enum MissionGotoWaypointMode POINT_TO_POINT;
        public static final enum MissionGotoWaypointMode SAFELY;
        private int value;

        static {
        }

        private MissionGotoWaypointMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.value == v;
        }

        public static MissionGotoWaypointMode find(int v) {
        }

        public int value() {
        }

        public static MissionGotoWaypointMode valueOf(String s) {
            return (MissionGotoWaypointMode)Enum.valueOf(MissionGotoWaypointMode.class, s);
        }

        public static MissionGotoWaypointMode[] values() {
            return (MissionGotoWaypointMode[])MissionGotoWaypointMode.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WaypointV2FlightPathMode extends Enum {
        private static final WaypointV2FlightPathMode[] $VALUES;
        public static final enum WaypointV2FlightPathMode COORDINATE_TURN;
        public static final enum WaypointV2FlightPathMode CURVATURE_CONTINUOUS_PASSED;
        public static final enum WaypointV2FlightPathMode GOTO_FIRST_POINT_ALONG_STRAIGHT_LINE;
        public static final enum WaypointV2FlightPathMode GOTO_POINT_CURVE_AND_STOP;
        public static final enum WaypointV2FlightPathMode GOTO_POINT_STRAIGHT_LINE_AND_STOP;
        public static final enum WaypointV2FlightPathMode STRAIGHT_OUT;
        public static final enum WaypointV2FlightPathMode UNKNOWN;
        private int value;

        static {
        }

        private WaypointV2FlightPathMode(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public boolean _equals(int v) {
            return this.value == v;
        }

        public static WaypointV2FlightPathMode find(int v) {
        }

        public int value() {
        }

        public static WaypointV2FlightPathMode valueOf(String s) {
        }

        public static WaypointV2FlightPathMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WaypointV2HeadingMode extends Enum {
        private static final WaypointV2HeadingMode[] $VALUES;
        public static final enum WaypointV2HeadingMode AUTO;
        public static final enum WaypointV2HeadingMode FIXED;
        public static final enum WaypointV2HeadingMode GIMBAL_YAW_FOLLOW;
        public static final enum WaypointV2HeadingMode MANUAL;
        public static final enum WaypointV2HeadingMode TOWARD_POINT_OF_INTEREST;
        public static final enum WaypointV2HeadingMode UNKNOWN;
        public static final enum WaypointV2HeadingMode WAYPOINT_CUSTOM;
        private int value;

        static {
        }

        private WaypointV2HeadingMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static WaypointV2HeadingMode find(int v) {
        }

        public int value() {
        }

        public static WaypointV2HeadingMode valueOf(String s) {
            return (WaypointV2HeadingMode)Enum.valueOf(WaypointV2HeadingMode.class, s);
        }

        public static WaypointV2HeadingMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WaypointV2TurnMode extends Enum {
        private static final WaypointV2TurnMode[] $VALUES;
        public static final enum WaypointV2TurnMode CLOCKWISE;
        public static final enum WaypointV2TurnMode COUNTER_CLOCKWISE;
        public static final enum WaypointV2TurnMode UNKNOWN;
        private int value;

        static {
        }

        private WaypointV2TurnMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static WaypointV2TurnMode find(int v) {
        }

        public int value() {
        }

        public static WaypointV2TurnMode valueOf(String s) {
        }

        public static WaypointV2TurnMode[] values() {
        }
    }

}

