package dji.common.mission.activetrack;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class QuickShotMode extends Enum {
    private static final QuickShotMode[] $VALUES;
    public static final enum QuickShotMode ASTEROID;
    public static final enum QuickShotMode BOOMERANG;
    public static final enum QuickShotMode CIRCLE;
    public static final enum QuickShotMode DOLLY_ZOOM;
    public static final enum QuickShotMode DRONIE;
    public static final enum QuickShotMode HELIX;
    public static final enum QuickShotMode ROCKET;
    public static final enum QuickShotMode UNKNOWN;
    private final int data;

    static {
    }

    private QuickShotMode(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.data == v;
    }

    public static QuickShotMode find(int v) {
    }

    public int value() {
    }

    public static QuickShotMode valueOf(String s) {
    }

    public static QuickShotMode[] values() {
    }
}

