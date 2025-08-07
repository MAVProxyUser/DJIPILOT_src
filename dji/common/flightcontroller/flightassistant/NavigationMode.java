package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NavigationMode extends Enum {
    private static final NavigationMode[] $VALUES;
    public static final enum NavigationMode APAS;
    public static final enum NavigationMode GO_HOME;
    public static final enum NavigationMode HYPER_LAPSE;
    public static final enum NavigationMode NONE;
    public static final enum NavigationMode PANORAMA;
    public static final enum NavigationMode POI;
    public static final enum NavigationMode PRECISE_LANDING;
    public static final enum NavigationMode QUICK_SHOT;
    public static final enum NavigationMode SMART_EYE;
    public static final enum NavigationMode SMART_TRACK;
    public static final enum NavigationMode TAP_FLY;
    public static final enum NavigationMode UNKNOWN;
    int data;

    static {
    }

    private NavigationMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static NavigationMode find(int v) {
        NavigationMode navigationMode0 = NavigationMode.UNKNOWN;
        NavigationMode[] arr_navigationMode = NavigationMode.values();
        for(int v1 = 0; v1 < arr_navigationMode.length; ++v1) {
            NavigationMode navigationMode1 = arr_navigationMode[v1];
            if(navigationMode1._equals(v)) {
                return navigationMode1;
            }
        }
        return navigationMode0;
    }

    public int value() {
    }

    public static NavigationMode valueOf(String s) {
    }

    public static NavigationMode[] values() {
    }
}

