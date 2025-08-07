package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TimeLapseSubMode extends Enum {
    private static final TimeLapseSubMode[] $VALUES;
    public static final enum TimeLapseSubMode FREE;
    public static final enum TimeLapseSubMode NONE;
    public static final enum TimeLapseSubMode PATHWAY;
    public static final enum TimeLapseSubMode POI;
    public static final enum TimeLapseSubMode STRAIGHT;
    public static final enum TimeLapseSubMode UNKNOWN;
    private final int data;

    static {
    }

    private TimeLapseSubMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static TimeLapseSubMode find(int v) {
    }

    public int value() {
    }

    public static TimeLapseSubMode valueOf(String s) {
        return (TimeLapseSubMode)Enum.valueOf(TimeLapseSubMode.class, s);
    }

    public static TimeLapseSubMode[] values() {
        return (TimeLapseSubMode[])TimeLapseSubMode.$VALUES.clone();
    }
}

