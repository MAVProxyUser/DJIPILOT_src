package dji.common.flightcontroller.flyzone;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlyZoneType extends Enum {
    private static final FlyZoneType[] $VALUES;
    public static final enum FlyZoneType CIRCLE;
    public static final enum FlyZoneType POLY;
    public static final enum FlyZoneType UNKNOWN;

    static {
    }

    private FlyZoneType(String s, int v) {
    }

    public static FlyZoneType valueOf(String s) {
    }

    public static FlyZoneType[] values() {
        return (FlyZoneType[])FlyZoneType.$VALUES.clone();
    }
}

