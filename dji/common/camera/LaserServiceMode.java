package dji.common.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LaserServiceMode extends Enum {
    private static final LaserServiceMode[] $VALUES;
    public static final enum LaserServiceMode ALWAYS_OPEN;
    public static final enum LaserServiceMode OPEN_WHEN_USED;
    public static final enum LaserServiceMode UNKNOWN;
    private int value;

    static {
    }

    private LaserServiceMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static LaserServiceMode find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static LaserServiceMode valueOf(String s) {
        return (LaserServiceMode)Enum.valueOf(LaserServiceMode.class, s);
    }

    public static LaserServiceMode[] values() {
    }
}

