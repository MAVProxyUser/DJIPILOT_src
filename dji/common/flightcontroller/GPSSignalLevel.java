package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class GPSSignalLevel extends Enum {
    private static final GPSSignalLevel[] $VALUES;
    public static final enum GPSSignalLevel LEVEL_0;
    public static final enum GPSSignalLevel LEVEL_1;
    public static final enum GPSSignalLevel LEVEL_10;
    public static final enum GPSSignalLevel LEVEL_2;
    public static final enum GPSSignalLevel LEVEL_3;
    public static final enum GPSSignalLevel LEVEL_4;
    public static final enum GPSSignalLevel LEVEL_5;
    public static final enum GPSSignalLevel LEVEL_6;
    public static final enum GPSSignalLevel LEVEL_7;
    public static final enum GPSSignalLevel LEVEL_8;
    public static final enum GPSSignalLevel LEVEL_9;
    public static final enum GPSSignalLevel NONE;
    private int data;

    static {
    }

    private GPSSignalLevel(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static GPSSignalLevel find(int v) {
    }

    public int value() {
        return this.data;
    }

    public static GPSSignalLevel valueOf(String s) {
    }

    public static GPSSignalLevel[] values() {
    }
}

