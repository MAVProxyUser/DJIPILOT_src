package dji.common.basestation;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BaseStationLocationType extends Enum {
    private static final BaseStationLocationType[] $VALUES;
    public static final enum BaseStationLocationType AUTO;
    public static final enum BaseStationLocationType MANUAL;
    public static final enum BaseStationLocationType UNKNOWN;
    private int value;

    static {
    }

    private BaseStationLocationType(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static BaseStationLocationType find(int v) {
    }

    public int value() {
    }

    public static BaseStationLocationType valueOf(String s) {
    }

    public static BaseStationLocationType[] values() {
        return (BaseStationLocationType[])BaseStationLocationType.$VALUES.clone();
    }
}

