package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlightMode extends Enum {
    private static final FlightMode[] $VALUES;
    public static final enum FlightMode ACTIVE_TRACK;
    public static final enum FlightMode ADSB_AVOIDING;
    public static final enum FlightMode ASSISTED_TAKEOFF;
    public static final enum FlightMode ATTI;
    public static final enum FlightMode ATTI_COURSE_LOCK;
    public static final enum FlightMode ATTI_HOVER;
    public static final enum FlightMode ATTI_LANDING;
    public static final enum FlightMode ATTI_LIMITED;
    public static final enum FlightMode AUTO_LANDING;
    public static final enum FlightMode AUTO_TAKEOFF;
    public static final enum FlightMode CINEMATIC;
    public static final enum FlightMode CLICK_GO;
    public static final enum FlightMode CONFIRM_LANDING;
    public static final enum FlightMode DETOUR;
    public static final enum FlightMode DRAW;
    public static final enum FlightMode FARMING;
    public static final enum FlightMode FPV;
    public static final enum FlightMode GO_HOME;
    public static final enum FlightMode GPS_ATTI;
    public static final enum FlightMode GPS_ATTI_WRISTBAND;
    public static final enum FlightMode GPS_BLAKE;
    public static final enum FlightMode GPS_COURSE_LOCK;
    public static final enum FlightMode GPS_FOLLOW_ME;
    public static final enum FlightMode GPS_HOME_LOCK;
    public static final enum FlightMode GPS_HOT_POINT;
    public static final enum FlightMode GPS_NOVICE;
    public static final enum FlightMode GPS_SPORT;
    public static final enum FlightMode GPS_WAYPOINT;
    public static final enum FlightMode HOVER;
    public static final enum FlightMode JOYSTICK;
    public static final enum FlightMode MANUAL;
    public static final enum FlightMode MOTORS_JUST_STARTED;
    public static final enum FlightMode MOTOR_STOP_LANDING;
    public static final enum FlightMode OMNI_MOVING;
    public static final enum FlightMode PALM_CONTROL;
    public static final enum FlightMode PANO;
    public static final enum FlightMode POI2;
    public static final enum FlightMode QUICK_SHOT;
    public static final enum FlightMode SMART_TRACK;
    public static final enum FlightMode TAP_FLY;
    public static final enum FlightMode TERRAIN_FOLLOW;
    public static final enum FlightMode TIME_LAPSE;
    public static final enum FlightMode TRACK_SPOTLIGHT;
    public static final enum FlightMode TRIPOD;
    public static final enum FlightMode UNKNOWN;
    private int data;
    private static volatile FlightMode[] flightModes;

    static {
        FlightMode.MANUAL = new FlightMode("MANUAL", 0, 0);
        FlightMode.ATTI = new FlightMode("ATTI", 1, 1);
        FlightMode.ATTI_COURSE_LOCK = new FlightMode("ATTI_COURSE_LOCK", 2, 2);
        FlightMode.ATTI_HOVER = new FlightMode("ATTI_HOVER", 3, 3);
        FlightMode.HOVER = new FlightMode("HOVER", 4, 4);
        FlightMode.GPS_BLAKE = new FlightMode("GPS_BLAKE", 5, 5);
        FlightMode.GPS_ATTI = new FlightMode("GPS_ATTI", 6, 6);
        FlightMode.GPS_COURSE_LOCK = new FlightMode("GPS_COURSE_LOCK", 7, 7);
        FlightMode.GPS_HOME_LOCK = new FlightMode("GPS_HOME_LOCK", 8, 8);
        FlightMode.GPS_HOT_POINT = new FlightMode("GPS_HOT_POINT", 9, 9);
        FlightMode.ASSISTED_TAKEOFF = new FlightMode("ASSISTED_TAKEOFF", 10, 10);
        FlightMode.AUTO_TAKEOFF = new FlightMode("AUTO_TAKEOFF", 11, 11);
        FlightMode.AUTO_LANDING = new FlightMode("AUTO_LANDING", 12, 12);
        FlightMode.ATTI_LANDING = new FlightMode("ATTI_LANDING", 13, 13);
        FlightMode.GPS_WAYPOINT = new FlightMode("GPS_WAYPOINT", 14, 14);
        FlightMode.GO_HOME = new FlightMode("GO_HOME", 15, 15);
        FlightMode.CLICK_GO = new FlightMode("CLICK_GO", 16, 16);
        FlightMode.JOYSTICK = new FlightMode("JOYSTICK", 17, 17);
        FlightMode.GPS_ATTI_WRISTBAND = new FlightMode("GPS_ATTI_WRISTBAND", 18, 18);
        FlightMode.CINEMATIC = new FlightMode("CINEMATIC", 19, 19);
        FlightMode.ATTI_LIMITED = new FlightMode("ATTI_LIMITED", 20, 23);
        FlightMode.DRAW = new FlightMode("DRAW", 21, 24);
        FlightMode.GPS_FOLLOW_ME = new FlightMode("GPS_FOLLOW_ME", 22, 25);
        FlightMode.ACTIVE_TRACK = new FlightMode("ACTIVE_TRACK", 23, 26);
        FlightMode.TAP_FLY = new FlightMode("TAP_FLY", 24, 27);
        FlightMode.PANO = new FlightMode("PANO", 25, 28);
        FlightMode.FARMING = new FlightMode("FARMING", 26, 29);
        FlightMode.FPV = new FlightMode("FPV", 27, 30);
        FlightMode.GPS_SPORT = new FlightMode("GPS_SPORT", 28, 0x1F);
        FlightMode.GPS_NOVICE = new FlightMode("GPS_NOVICE", 29, 0x20);
        FlightMode.CONFIRM_LANDING = new FlightMode("CONFIRM_LANDING", 30, 33);
        FlightMode.TERRAIN_FOLLOW = new FlightMode("TERRAIN_FOLLOW", 0x1F, 35);
        FlightMode.PALM_CONTROL = new FlightMode("PALM_CONTROL", 0x20, 36);
        FlightMode.QUICK_SHOT = new FlightMode("QUICK_SHOT", 33, 37);
        FlightMode.TRIPOD = new FlightMode("TRIPOD", 34, 38);
        FlightMode.TRACK_SPOTLIGHT = new FlightMode("TRACK_SPOTLIGHT", 35, 39);
        FlightMode.MOTORS_JUST_STARTED = new FlightMode("MOTORS_JUST_STARTED", 36, 41);
        FlightMode.DETOUR = new FlightMode("DETOUR", 37, 43);
        FlightMode.TIME_LAPSE = new FlightMode("TIME_LAPSE", 38, 46);
        FlightMode.POI2 = new FlightMode("POI2", 39, 50);
        FlightMode.OMNI_MOVING = new FlightMode("OMNI_MOVING", 40, 49);
        FlightMode.ADSB_AVOIDING = new FlightMode("ADSB_AVOIDING", 41, 49);
        FlightMode.SMART_TRACK = new FlightMode("SMART_TRACK", 42, 51);
        FlightMode.MOTOR_STOP_LANDING = new FlightMode("MOTOR_STOP_LANDING", 43, 52);
        FlightMode.UNKNOWN = new FlightMode("UNKNOWN", 44, 0xFF);
        FlightMode.$VALUES = new FlightMode[]{FlightMode.MANUAL, FlightMode.ATTI, FlightMode.ATTI_COURSE_LOCK, FlightMode.ATTI_HOVER, FlightMode.HOVER, FlightMode.GPS_BLAKE, FlightMode.GPS_ATTI, FlightMode.GPS_COURSE_LOCK, FlightMode.GPS_HOME_LOCK, FlightMode.GPS_HOT_POINT, FlightMode.ASSISTED_TAKEOFF, FlightMode.AUTO_TAKEOFF, FlightMode.AUTO_LANDING, FlightMode.ATTI_LANDING, FlightMode.GPS_WAYPOINT, FlightMode.GO_HOME, FlightMode.CLICK_GO, FlightMode.JOYSTICK, FlightMode.GPS_ATTI_WRISTBAND, FlightMode.CINEMATIC, FlightMode.ATTI_LIMITED, FlightMode.DRAW, FlightMode.GPS_FOLLOW_ME, FlightMode.ACTIVE_TRACK, FlightMode.TAP_FLY, FlightMode.PANO, FlightMode.FARMING, FlightMode.FPV, FlightMode.GPS_SPORT, FlightMode.GPS_NOVICE, FlightMode.CONFIRM_LANDING, FlightMode.TERRAIN_FOLLOW, FlightMode.PALM_CONTROL, FlightMode.QUICK_SHOT, FlightMode.TRIPOD, FlightMode.TRACK_SPOTLIGHT, FlightMode.MOTORS_JUST_STARTED, FlightMode.DETOUR, FlightMode.TIME_LAPSE, FlightMode.POI2, FlightMode.OMNI_MOVING, FlightMode.ADSB_AVOIDING, FlightMode.SMART_TRACK, FlightMode.MOTOR_STOP_LANDING, FlightMode.UNKNOWN};
    }

    private FlightMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static FlightMode find(int v) {
    }

    public int value() {
    }

    public static FlightMode valueOf(String s) {
    }

    public static FlightMode[] values() {
        return (FlightMode[])FlightMode.$VALUES.clone();
    }
}

