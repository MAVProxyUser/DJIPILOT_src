package dji.common.flysafe;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UnlockZoneType extends Enum {
    private static final UnlockZoneType[] $VALUES;
    public static final enum UnlockZoneType CIRCLE_UNLOCK_AREA;
    public static final enum UnlockZoneType COUNTRY_UNLOCK;
    public static final enum UnlockZoneType GEO_UNLOCK;
    public static final enum UnlockZoneType HEIGHT_UNLOCK;
    public static final enum UnlockZoneType PENTAGON_UNLOCK;
    public static final enum UnlockZoneType UNKNOWN;
    private int value;

    static {
    }

    private UnlockZoneType(String s, int v, int v1) {
    }

    public static UnlockZoneType find(int v) {
    }

    public static UnlockZoneType valueOf(String s) {
        return (UnlockZoneType)Enum.valueOf(UnlockZoneType.class, s);
    }

    public static UnlockZoneType[] values() {
    }
}

