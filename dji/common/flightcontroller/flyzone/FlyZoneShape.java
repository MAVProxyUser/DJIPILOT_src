package dji.common.flightcontroller.flyzone;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlyZoneShape extends Enum {
    private static final FlyZoneShape[] $VALUES;
    public static final enum FlyZoneShape CONE;
    public static final enum FlyZoneShape CYLINDER;
    public static final enum FlyZoneShape UNKNOWN;
    private int data;

    static {
    }

    private FlyZoneShape(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static FlyZoneShape find(int v) {
    }

    public int value() {
    }

    public static FlyZoneShape valueOf(String s) {
    }

    public static FlyZoneShape[] values() {
    }
}

