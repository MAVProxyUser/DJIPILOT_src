package dji.common.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ThermalVersion extends Enum {
    private static final ThermalVersion[] $VALUES;
    public static final enum ThermalVersion XT_ADVANCED_RADIOMETRY_ENABLED;
    public static final enum ThermalVersion XT_STANDARD;

    static {
    }

    private ThermalVersion(String s, int v) {
    }

    public static ThermalVersion valueOf(String s) {
    }

    public static ThermalVersion[] values() {
        return (ThermalVersion[])ThermalVersion.$VALUES.clone();
    }
}

