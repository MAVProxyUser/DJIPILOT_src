package dji.common.gimbal;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class GimbalMode extends Enum {
    private static final GimbalMode[] $VALUES;
    public static final enum GimbalMode FPV;
    public static final enum GimbalMode FREE;
    public static final enum GimbalMode UNKNOWN;
    public static final enum GimbalMode YAW_FOLLOW;
    private int value;

    static {
        GimbalMode.FREE = new GimbalMode("FREE", 0, 0);
        GimbalMode.FPV = new GimbalMode("FPV", 1, 1);
        GimbalMode.YAW_FOLLOW = new GimbalMode("YAW_FOLLOW", 2, 2);
        GimbalMode.UNKNOWN = new GimbalMode("UNKNOWN", 3, 0xFF);
        GimbalMode.$VALUES = new GimbalMode[]{GimbalMode.FREE, GimbalMode.FPV, GimbalMode.YAW_FOLLOW, GimbalMode.UNKNOWN};
    }

    private GimbalMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static GimbalMode find(int v) {
        GimbalMode gimbalMode0 = GimbalMode.FREE;
        for(int v1 = 0; v1 < GimbalMode.values().length; ++v1) {
            if(GimbalMode.values()[v1]._equals(v)) {
                return GimbalMode.values()[v1];
            }
        }
        return gimbalMode0;
    }

    public int value() {
    }

    public static GimbalMode valueOf(String s) {
    }

    public static GimbalMode[] values() {
        return (GimbalMode[])GimbalMode.$VALUES.clone();
    }
}

