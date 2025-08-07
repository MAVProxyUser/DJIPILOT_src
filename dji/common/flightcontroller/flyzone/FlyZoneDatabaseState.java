package dji.common.flightcontroller.flyzone;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlyZoneDatabaseState extends Enum {
    private static final FlyZoneDatabaseState[] $VALUES;
    public static final enum FlyZoneDatabaseState INITIALIZING;
    public static final enum FlyZoneDatabaseState NO_INTERNET_CONNECTION;
    public static final enum FlyZoneDatabaseState OUT_OF_DATE;
    public static final enum FlyZoneDatabaseState UNKNOWN;
    public static final enum FlyZoneDatabaseState UP_TO_DATE;
    private final int value;

    static {
    }

    private FlyZoneDatabaseState(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    private boolean _equals(int v) {
    }

    public static FlyZoneDatabaseState find(int v) {
        FlyZoneDatabaseState flyZoneDatabaseState0 = FlyZoneDatabaseState.UNKNOWN;
        for(int v1 = 0; v1 < FlyZoneDatabaseState.values().length; ++v1) {
            if(FlyZoneDatabaseState.values()[v1]._equals(v)) {
                return FlyZoneDatabaseState.values()[v1];
            }
        }
        return flyZoneDatabaseState0;
    }

    public int value() {
    }

    public static FlyZoneDatabaseState valueOf(String s) {
    }

    public static FlyZoneDatabaseState[] values() {
        return (FlyZoneDatabaseState[])FlyZoneDatabaseState.$VALUES.clone();
    }
}

