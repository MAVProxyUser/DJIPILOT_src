package dji.common.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class GimbalAxis extends Enum {
    private static final GimbalAxis[] $VALUES;
    public static final enum GimbalAxis PITCH;
    public static final enum GimbalAxis ROLL;
    public static final enum GimbalAxis YAW;
    private int value;

    static {
    }

    private GimbalAxis(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public boolean _equals(int v) {
    }

    public static GimbalAxis find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static GimbalAxis valueOf(String s) {
    }

    public static GimbalAxis[] values() {
    }
}

