package dji.common.batterybox;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BoxType extends Enum {
    private static final BoxType[] $VALUES;
    public static final enum BoxType SLOT_NUM_12;
    public static final enum BoxType UNKNOWN;
    private int type;

    static {
    }

    private BoxType(String s, int v, int v1) {
        super(s, v);
        this.type = v1;
    }

    private boolean _equals(int v) {
    }

    public static BoxType find(int v) {
    }

    public int value() {
    }

    public static BoxType valueOf(String s) {
    }

    public static BoxType[] values() {
    }
}

