package dji.common.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SecondaryVideoDisplayMode extends Enum {
    private static final SecondaryVideoDisplayMode[] $VALUES;
    public static final enum SecondaryVideoDisplayMode SOURCE_1_MAIN;
    public static final enum SecondaryVideoDisplayMode SOURCE_1_ONLY;
    public static final enum SecondaryVideoDisplayMode SOURCE_2_MAIN;
    public static final enum SecondaryVideoDisplayMode SOURCE_2_ONLY;
    public static final enum SecondaryVideoDisplayMode UNKNOWN;
    private int value;

    static {
    }

    private SecondaryVideoDisplayMode(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static SecondaryVideoDisplayMode find(int v) {
        SecondaryVideoDisplayMode secondaryVideoDisplayMode0 = SecondaryVideoDisplayMode.UNKNOWN;
        for(int v1 = 0; v1 < SecondaryVideoDisplayMode.values().length; ++v1) {
            if(SecondaryVideoDisplayMode.values()[v1]._equals(v)) {
                return SecondaryVideoDisplayMode.values()[v1];
            }
        }
        return secondaryVideoDisplayMode0;
    }

    public int value() {
    }

    public static SecondaryVideoDisplayMode valueOf(String s) {
    }

    public static SecondaryVideoDisplayMode[] values() {
    }
}

