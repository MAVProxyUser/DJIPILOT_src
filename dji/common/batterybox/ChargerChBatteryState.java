package dji.common.batterybox;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ChargerChBatteryState extends Enum {
    private static final ChargerChBatteryState[] $VALUES;
    public static final enum ChargerChBatteryState CH_BAT_AVAILABLE;
    public static final enum ChargerChBatteryState CH_BAT_CHARGING;
    public static final enum ChargerChBatteryState CH_BAT_COMMUNICATION_ABNORMAL;
    public static final enum ChargerChBatteryState CH_BAT_FULL;
    public static final enum ChargerChBatteryState CH_BAT_NOT_AVAILABLE;
    public static final enum ChargerChBatteryState CH_BAT_QUICK_CHARGING;
    public static final enum ChargerChBatteryState CH_BAT_RECOVERABLE_ABNORMAL;
    public static final enum ChargerChBatteryState CH_BAT_SHUTDOWN;
    public static final enum ChargerChBatteryState CH_BAT_STATUS_MAX;
    public static final enum ChargerChBatteryState CH_BAT_UNRECOVERABLE_ABNORMAL;
    public static final enum ChargerChBatteryState UNKNOWN;
    private int state;

    static {
        ChargerChBatteryState.CH_BAT_NOT_AVAILABLE = new ChargerChBatteryState("CH_BAT_NOT_AVAILABLE", 0, 0);
        ChargerChBatteryState.CH_BAT_AVAILABLE = new ChargerChBatteryState("CH_BAT_AVAILABLE", 1, 1);
        ChargerChBatteryState.CH_BAT_CHARGING = new ChargerChBatteryState("CH_BAT_CHARGING", 2, 2);
        ChargerChBatteryState.CH_BAT_QUICK_CHARGING = new ChargerChBatteryState("CH_BAT_QUICK_CHARGING", 3, 3);
        ChargerChBatteryState.CH_BAT_FULL = new ChargerChBatteryState("CH_BAT_FULL", 4, 4);
        ChargerChBatteryState.CH_BAT_COMMUNICATION_ABNORMAL = new ChargerChBatteryState("CH_BAT_COMMUNICATION_ABNORMAL", 5, 5);
        ChargerChBatteryState.CH_BAT_RECOVERABLE_ABNORMAL = new ChargerChBatteryState("CH_BAT_RECOVERABLE_ABNORMAL", 6, 6);
        ChargerChBatteryState.CH_BAT_UNRECOVERABLE_ABNORMAL = new ChargerChBatteryState("CH_BAT_UNRECOVERABLE_ABNORMAL", 7, 7);
        ChargerChBatteryState.CH_BAT_SHUTDOWN = new ChargerChBatteryState("CH_BAT_SHUTDOWN", 8, 8);
        ChargerChBatteryState.CH_BAT_STATUS_MAX = new ChargerChBatteryState("CH_BAT_STATUS_MAX", 9, 9);
        ChargerChBatteryState.UNKNOWN = new ChargerChBatteryState("UNKNOWN", 10, 0xFF);
        ChargerChBatteryState.$VALUES = new ChargerChBatteryState[]{ChargerChBatteryState.CH_BAT_NOT_AVAILABLE, ChargerChBatteryState.CH_BAT_AVAILABLE, ChargerChBatteryState.CH_BAT_CHARGING, ChargerChBatteryState.CH_BAT_QUICK_CHARGING, ChargerChBatteryState.CH_BAT_FULL, ChargerChBatteryState.CH_BAT_COMMUNICATION_ABNORMAL, ChargerChBatteryState.CH_BAT_RECOVERABLE_ABNORMAL, ChargerChBatteryState.CH_BAT_UNRECOVERABLE_ABNORMAL, ChargerChBatteryState.CH_BAT_SHUTDOWN, ChargerChBatteryState.CH_BAT_STATUS_MAX, ChargerChBatteryState.UNKNOWN};
    }

    private ChargerChBatteryState(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static ChargerChBatteryState find(int v) {
    }

    public int value() {
    }

    public static ChargerChBatteryState valueOf(String s) {
    }

    public static ChargerChBatteryState[] values() {
    }
}

