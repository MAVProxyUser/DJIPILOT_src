package dji.common.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SSDCapacity extends Enum {
    private static final SSDCapacity[] $VALUES;
    public static final enum SSDCapacity CAPACITY_1_TB;
    public static final enum SSDCapacity CAPACITY_256_GB;
    public static final enum SSDCapacity CAPACITY_512_GB;
    public static final enum SSDCapacity UNKNOWN;
    private int value;

    static {
    }

    private SSDCapacity(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static SSDCapacity find(int v) {
    }

    public int value() {
    }

    public static SSDCapacity valueOf(String s) {
    }

    public static SSDCapacity[] values() {
    }
}

