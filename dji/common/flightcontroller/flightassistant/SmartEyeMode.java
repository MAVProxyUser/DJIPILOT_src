package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SmartEyeMode extends Enum {
    private static final SmartEyeMode[] $VALUES;
    public static final enum SmartEyeMode CIRCLE;
    public static final enum SmartEyeMode FREE;
    public static final enum SmartEyeMode PROFILE;
    public static final enum SmartEyeMode TRACE;
    public static final enum SmartEyeMode UNKNOWN;
    int data;

    static {
    }

    private SmartEyeMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static SmartEyeMode find(int v) {
    }

    public int value() {
    }

    public static SmartEyeMode valueOf(String s) {
    }

    public static SmartEyeMode[] values() {
        return (SmartEyeMode[])SmartEyeMode.$VALUES.clone();
    }
}

