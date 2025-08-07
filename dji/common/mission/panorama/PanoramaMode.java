package dji.common.mission.panorama;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PanoramaMode extends Enum {
    private static final PanoramaMode[] $VALUES;
    public static final enum PanoramaMode FULL_CIRCLE;
    public static final enum PanoramaMode HALF_CIRCLE;
    public static final enum PanoramaMode UNKNOWN;
    private int value;

    static {
    }

    private PanoramaMode(String s, int v, int v1) {
    }

    public static PanoramaMode find(int v) {
    }

    public int value() {
    }

    public static PanoramaMode valueOf(String s) {
    }

    public static PanoramaMode[] values() {
        return (PanoramaMode[])PanoramaMode.$VALUES.clone();
    }
}

