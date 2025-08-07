package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NavigationModeException extends Enum {
    private static final NavigationModeException[] $VALUES;
    public static final enum NavigationModeException DISTANCE_LIMIT;
    public static final enum NavigationModeException HEIGHT_LIMIT;
    public static final enum NavigationModeException INVALID;
    public static final enum NavigationModeException IN_NFZ;
    public static final enum NavigationModeException NONE;
    public static final enum NavigationModeException UNKNOWN;
    int data;

    static {
    }

    private NavigationModeException(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static NavigationModeException find(int v) {
        NavigationModeException navigationModeException0 = NavigationModeException.UNKNOWN;
        NavigationModeException[] arr_navigationModeException = NavigationModeException.values();
        for(int v1 = 0; v1 < arr_navigationModeException.length; ++v1) {
            NavigationModeException navigationModeException1 = arr_navigationModeException[v1];
            if(navigationModeException1._equals(v)) {
                return navigationModeException1;
            }
        }
        return navigationModeException0;
    }

    public int value() {
    }

    public static NavigationModeException valueOf(String s) {
    }

    public static NavigationModeException[] values() {
    }
}

