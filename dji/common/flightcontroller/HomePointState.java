package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HomePointState extends Enum {
    private static final HomePointState[] $VALUES;
    public static final enum HomePointState NONE;
    public static final enum HomePointState RECORD;
    public static final enum HomePointState UPDATE;
    private int _value;
    private static volatile HomePointState[] sValues;

    static {
    }

    private HomePointState(String s, int v, int v1) {
    }

    public boolean belongsTo(int v) {
        return this._value == v;
    }

    public static HomePointState find(int v) {
    }

    public int value() {
    }

    public static HomePointState valueOf(String s) {
    }

    public static HomePointState[] values() {
    }
}

