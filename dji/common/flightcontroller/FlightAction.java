package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlightAction extends Enum {
    private static final FlightAction[] $VALUES;
    public static final enum FlightAction AIRPORT_AVOID_LANDING;
    public static final enum FlightAction API_AUTO_GOHOME;
    public static final enum FlightAction API_AUTO_LANDING;
    public static final enum FlightAction API_AUTO_TAKEOFF;
    public static final enum FlightAction APP_AUTO_GOHOME;
    public static final enum FlightAction APP_AUTO_LANDING;
    public static final enum FlightAction APP_AUTO_TAKEOFF;
    public static final enum FlightAction APP_REQUEST_FORCE_LANDING;
    public static final enum FlightAction APP_WP_MISSION;
    public static final enum FlightAction AVOID_GROUND_LANDING;
    public static final enum FlightAction BATTERY_FORCE_LANDING;
    public static final enum FlightAction FAKEBATTERY_LANDING;
    public static final enum FlightAction GOHOME_AVOID;
    public static final enum FlightAction GOHOME_FINISH;
    public static final enum FlightAction IMUERROR_RTH;
    public static final enum FlightAction LANDING_FOR_PLANE;
    public static final enum FlightAction LOW_VOLTAGE_GOHOME;
    public static final enum FlightAction LOW_VOLTAGE_LANDING;
    public static final enum FlightAction MC_PROTECT_GOHOME;
    public static final enum FlightAction MOTORBLOCK_LANDING;
    public static final enum FlightAction NONE;
    public static final enum FlightAction OUTOF_CONTROL_GOHOME;
    public static final enum FlightAction RC_ASSISTANT_TAKEOFF;
    public static final enum FlightAction RC_AUTO_LANDING;
    public static final enum FlightAction RC_AUTO_TAKEOFF;
    public static final enum FlightAction RC_ONEKEY_GOHOME;
    public static final enum FlightAction RTH_COMING_OBSTACLE_LANDING;
    public static final enum FlightAction SERIOUS_LOW_VOLTAGE_LANDING;
    public static final enum FlightAction SMART_POWER_GOHOME;
    public static final enum FlightAction SMART_POWER_LANDING;
    public static final enum FlightAction TOO_CLOSE_GOHOME_LANDING;
    public static final enum FlightAction TOO_FAR_GOHOME_LANDING;
    public static final enum FlightAction VERT_LOW_LIMIT_LANDING;
    public static final enum FlightAction WARNING_POWER_GOHOME;
    public static final enum FlightAction WARNING_POWER_LANDING;
    public static final enum FlightAction WP_AUTO_TAKEOFF;
    private int _value;
    private static volatile FlightAction[] sValues;

    static {
        FlightAction.NONE = new FlightAction("NONE", 0, 0);
        FlightAction.WARNING_POWER_GOHOME = new FlightAction("WARNING_POWER_GOHOME", 1, 1);
        FlightAction.WARNING_POWER_LANDING = new FlightAction("WARNING_POWER_LANDING", 2, 2);
        FlightAction.SMART_POWER_GOHOME = new FlightAction("SMART_POWER_GOHOME", 3, 3);
        FlightAction.SMART_POWER_LANDING = new FlightAction("SMART_POWER_LANDING", 4, 4);
        FlightAction.LOW_VOLTAGE_LANDING = new FlightAction("LOW_VOLTAGE_LANDING", 5, 5);
        FlightAction.LOW_VOLTAGE_GOHOME = new FlightAction("LOW_VOLTAGE_GOHOME", 6, 6);
        FlightAction.SERIOUS_LOW_VOLTAGE_LANDING = new FlightAction("SERIOUS_LOW_VOLTAGE_LANDING", 7, 7);
        FlightAction.RC_ONEKEY_GOHOME = new FlightAction("RC_ONEKEY_GOHOME", 8, 8);
        FlightAction.RC_ASSISTANT_TAKEOFF = new FlightAction("RC_ASSISTANT_TAKEOFF", 9, 9);
        FlightAction.RC_AUTO_TAKEOFF = new FlightAction("RC_AUTO_TAKEOFF", 10, 10);
        FlightAction.RC_AUTO_LANDING = new FlightAction("RC_AUTO_LANDING", 11, 11);
        FlightAction.APP_AUTO_GOHOME = new FlightAction("APP_AUTO_GOHOME", 12, 12);
        FlightAction.APP_AUTO_LANDING = new FlightAction("APP_AUTO_LANDING", 13, 13);
        FlightAction.APP_AUTO_TAKEOFF = new FlightAction("APP_AUTO_TAKEOFF", 14, 14);
        FlightAction.OUTOF_CONTROL_GOHOME = new FlightAction("OUTOF_CONTROL_GOHOME", 15, 15);
        FlightAction.API_AUTO_TAKEOFF = new FlightAction("API_AUTO_TAKEOFF", 16, 16);
        FlightAction.API_AUTO_LANDING = new FlightAction("API_AUTO_LANDING", 17, 17);
        FlightAction.API_AUTO_GOHOME = new FlightAction("API_AUTO_GOHOME", 18, 18);
        FlightAction.AVOID_GROUND_LANDING = new FlightAction("AVOID_GROUND_LANDING", 19, 19);
        FlightAction.AIRPORT_AVOID_LANDING = new FlightAction("AIRPORT_AVOID_LANDING", 20, 20);
        FlightAction.TOO_CLOSE_GOHOME_LANDING = new FlightAction("TOO_CLOSE_GOHOME_LANDING", 21, 21);
        FlightAction.TOO_FAR_GOHOME_LANDING = new FlightAction("TOO_FAR_GOHOME_LANDING", 22, 22);
        FlightAction.APP_WP_MISSION = new FlightAction("APP_WP_MISSION", 23, 23);
        FlightAction.WP_AUTO_TAKEOFF = new FlightAction("WP_AUTO_TAKEOFF", 24, 24);
        FlightAction.GOHOME_AVOID = new FlightAction("GOHOME_AVOID", 25, 25);
        FlightAction.GOHOME_FINISH = new FlightAction("GOHOME_FINISH", 26, 26);
        FlightAction.VERT_LOW_LIMIT_LANDING = new FlightAction("VERT_LOW_LIMIT_LANDING", 27, 27);
        FlightAction.BATTERY_FORCE_LANDING = new FlightAction("BATTERY_FORCE_LANDING", 28, 28);
        FlightAction.MC_PROTECT_GOHOME = new FlightAction("MC_PROTECT_GOHOME", 29, 29);
        FlightAction.MOTORBLOCK_LANDING = new FlightAction("MOTORBLOCK_LANDING", 30, 30);
        FlightAction.APP_REQUEST_FORCE_LANDING = new FlightAction("APP_REQUEST_FORCE_LANDING", 0x1F, 0x1F);
        FlightAction.FAKEBATTERY_LANDING = new FlightAction("FAKEBATTERY_LANDING", 0x20, 0x20);
        FlightAction.RTH_COMING_OBSTACLE_LANDING = new FlightAction("RTH_COMING_OBSTACLE_LANDING", 33, 33);
        FlightAction.IMUERROR_RTH = new FlightAction("IMUERROR_RTH", 34, 34);
        FlightAction.LANDING_FOR_PLANE = new FlightAction("LANDING_FOR_PLANE", 35, 38);
        FlightAction.$VALUES = new FlightAction[]{FlightAction.NONE, FlightAction.WARNING_POWER_GOHOME, FlightAction.WARNING_POWER_LANDING, FlightAction.SMART_POWER_GOHOME, FlightAction.SMART_POWER_LANDING, FlightAction.LOW_VOLTAGE_LANDING, FlightAction.LOW_VOLTAGE_GOHOME, FlightAction.SERIOUS_LOW_VOLTAGE_LANDING, FlightAction.RC_ONEKEY_GOHOME, FlightAction.RC_ASSISTANT_TAKEOFF, FlightAction.RC_AUTO_TAKEOFF, FlightAction.RC_AUTO_LANDING, FlightAction.APP_AUTO_GOHOME, FlightAction.APP_AUTO_LANDING, FlightAction.APP_AUTO_TAKEOFF, FlightAction.OUTOF_CONTROL_GOHOME, FlightAction.API_AUTO_TAKEOFF, FlightAction.API_AUTO_LANDING, FlightAction.API_AUTO_GOHOME, FlightAction.AVOID_GROUND_LANDING, FlightAction.AIRPORT_AVOID_LANDING, FlightAction.TOO_CLOSE_GOHOME_LANDING, FlightAction.TOO_FAR_GOHOME_LANDING, FlightAction.APP_WP_MISSION, FlightAction.WP_AUTO_TAKEOFF, FlightAction.GOHOME_AVOID, FlightAction.GOHOME_FINISH, FlightAction.VERT_LOW_LIMIT_LANDING, FlightAction.BATTERY_FORCE_LANDING, FlightAction.MC_PROTECT_GOHOME, FlightAction.MOTORBLOCK_LANDING, FlightAction.APP_REQUEST_FORCE_LANDING, FlightAction.FAKEBATTERY_LANDING, FlightAction.RTH_COMING_OBSTACLE_LANDING, FlightAction.IMUERROR_RTH, FlightAction.LANDING_FOR_PLANE};
        FlightAction.sValues = null;
    }

    private FlightAction(String s, int v, int v1) {
    }

    public boolean belongsTo(int v) {
        return this._value == v;
    }

    public static FlightAction find(int v) {
    }

    public int value() {
    }

    public static FlightAction valueOf(String s) {
    }

    public static FlightAction[] values() {
    }
}

