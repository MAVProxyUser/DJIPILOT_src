package dji.common.gimbal.XPortState;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DetectionResultOnAxis extends Enum {
    private static final DetectionResultOnAxis[] $VALUES;
    public static final enum DetectionResultOnAxis BAD;
    public static final enum DetectionResultOnAxis GOOD;
    public static final enum DetectionResultOnAxis GREAT;
    public static final enum DetectionResultOnAxis UNKNOWN;
    private final int data;

    static {
    }

    private DetectionResultOnAxis(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static DetectionResultOnAxis find(int v) {
    }

    public int value() {
        return this.data;
    }

    public static DetectionResultOnAxis valueOf(String s) {
        return (DetectionResultOnAxis)Enum.valueOf(DetectionResultOnAxis.class, s);
    }

    public static DetectionResultOnAxis[] values() {
    }
}

