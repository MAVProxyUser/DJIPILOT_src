package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LandingGearMode extends Enum {
    private static final LandingGearMode[] $VALUES;
    public static final enum LandingGearMode AUTO;
    public static final enum LandingGearMode MANUAL;
    public static final enum LandingGearMode TRANSPORT;
    public static final enum LandingGearMode UNKNOWN;
    private int data;

    static {
    }

    private LandingGearMode(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static LandingGearMode find(int v) {
    }

    public int value() {
    }

    public static LandingGearMode valueOf(String s) {
    }

    public static LandingGearMode[] values() {
        return (LandingGearMode[])LandingGearMode.$VALUES.clone();
    }
}

