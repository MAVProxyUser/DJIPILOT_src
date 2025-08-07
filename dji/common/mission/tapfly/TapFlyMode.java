package dji.common.mission.tapfly;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TapFlyMode extends Enum {
    private static final TapFlyMode[] $VALUES;
    public static final enum TapFlyMode BACKWARD;
    public static final enum TapFlyMode FORWARD;
    public static final enum TapFlyMode FREE;
    public static final enum TapFlyMode UNKNOWN;
    private final int value;

    static {
    }

    private TapFlyMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static TapFlyMode find(int v) {
    }

    public int value() {
    }

    public static TapFlyMode valueOf(String s) {
        return (TapFlyMode)Enum.valueOf(TapFlyMode.class, s);
    }

    public static TapFlyMode[] values() {
    }
}

