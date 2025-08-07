package dji.common.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PhysicalSource extends Enum {
    public interface Callback {
        void onUpdate(PhysicalSource arg1);
    }

    private static final PhysicalSource[] $VALUES;
    public static final enum PhysicalSource AV;
    public static final enum PhysicalSource EXT;
    public static final enum PhysicalSource FPV_CAM;
    public static final enum PhysicalSource HDMI;
    public static final enum PhysicalSource LB;
    public static final enum PhysicalSource LEFT_CAM;
    public static final enum PhysicalSource MAIN_CAM;
    public static final enum PhysicalSource RIGHT_CAM;
    public static final enum PhysicalSource TOP_CAM;
    public static final enum PhysicalSource UNKNOWN;
    private int value;

    static {
    }

    private PhysicalSource(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static PhysicalSource find(int v) {
    }

    public int value() {
    }

    public static PhysicalSource valueOf(String s) {
    }

    public static PhysicalSource[] values() {
    }
}

