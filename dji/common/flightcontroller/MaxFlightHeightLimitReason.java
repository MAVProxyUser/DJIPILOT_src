package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MaxFlightHeightLimitReason extends Enum {
    private static final MaxFlightHeightLimitReason[] $VALUES;
    public static final enum MaxFlightHeightLimitReason AVOID_GROUND;
    public static final enum MaxFlightHeightLimitReason NON_GPS;
    public static final enum MaxFlightHeightLimitReason NON_LIMIT;
    public static final enum MaxFlightHeightLimitReason NORMAL_LIMIT;
    public static final enum MaxFlightHeightLimitReason ORIENTATION_GO;
    public static final enum MaxFlightHeightLimitReason ORIENTATION_NEED_CALI;
    public static final enum MaxFlightHeightLimitReason UNKNOWN;
    private int _value;

    static {
    }

    private MaxFlightHeightLimitReason(String s, int v, int v1) {
    }

    public static MaxFlightHeightLimitReason find(int v) {
    }

    public static MaxFlightHeightLimitReason valueOf(String s) {
    }

    public static MaxFlightHeightLimitReason[] values() {
    }
}

