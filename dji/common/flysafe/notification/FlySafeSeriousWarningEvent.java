package dji.common.flysafe.notification;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlySafeSeriousWarningEvent extends Enum {
    private static final FlySafeSeriousWarningEvent[] $VALUES;
    public static final enum FlySafeSeriousWarningEvent IN_AUTHORIZATION_ZONE_WITHOUT_UNLOCKING;
    public static final enum FlySafeSeriousWarningEvent IN_LIMIT_HEIGHT_AREA;
    public static final enum FlySafeSeriousWarningEvent IN_NO_FLY_ZONE;
    public static final enum FlySafeSeriousWarningEvent IN_UNLOCKED_AUTHORIZATION_ZONE;
    public static final enum FlySafeSeriousWarningEvent UNKNOWN;
    private static volatile FlySafeSeriousWarningEvent[] sValues;
    private final int value;

    static {
    }

    private FlySafeSeriousWarningEvent(String s, int v, int v1) {
    }

    public static FlySafeSeriousWarningEvent fromValue(int v) {
        if(FlySafeSeriousWarningEvent.sValues == null) {
            FlySafeSeriousWarningEvent.sValues = FlySafeSeriousWarningEvent.values();
        }
        FlySafeSeriousWarningEvent[] arr_flySafeSeriousWarningEvent = FlySafeSeriousWarningEvent.sValues;
        for(int v1 = 0; v1 < arr_flySafeSeriousWarningEvent.length; ++v1) {
            FlySafeSeriousWarningEvent flySafeSeriousWarningEvent0 = arr_flySafeSeriousWarningEvent[v1];
            if(flySafeSeriousWarningEvent0.value == v) {
                return flySafeSeriousWarningEvent0;
            }
        }
        return FlySafeSeriousWarningEvent.UNKNOWN;
    }

    public static FlySafeSeriousWarningEvent valueOf(String s) {
    }

    public static FlySafeSeriousWarningEvent[] values() {
    }
}

