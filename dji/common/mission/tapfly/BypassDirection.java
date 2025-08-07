package dji.common.mission.tapfly;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BypassDirection extends Enum {
    private static final BypassDirection[] $VALUES;
    public static final enum BypassDirection LEFT;
    public static final enum BypassDirection NONE;
    public static final enum BypassDirection OVER;
    public static final enum BypassDirection RIGHT;
    public static final enum BypassDirection UNKNOWN;
    private int value;

    static {
    }

    private BypassDirection(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public boolean _equals(int v) {
    }

    public static BypassDirection find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static BypassDirection valueOf(String s) {
        return (BypassDirection)Enum.valueOf(BypassDirection.class, s);
    }

    public static BypassDirection[] values() {
        return (BypassDirection[])BypassDirection.$VALUES.clone();
    }
}

