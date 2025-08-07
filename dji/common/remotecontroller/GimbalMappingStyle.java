package dji.common.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class GimbalMappingStyle extends Enum {
    private static final GimbalMappingStyle[] $VALUES;
    public static final enum GimbalMappingStyle CUSTOM;
    public static final enum GimbalMappingStyle DEFAULT;
    public static final enum GimbalMappingStyle UNKNOWN;
    private int value;

    static {
    }

    private GimbalMappingStyle(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public boolean _equals(int v) {
    }

    public static GimbalMappingStyle find(int v) {
        GimbalMappingStyle gimbalMappingStyle0 = GimbalMappingStyle.UNKNOWN;
        for(int v1 = 0; v1 < GimbalMappingStyle.values().length; ++v1) {
            if(GimbalMappingStyle.values()[v1]._equals(v)) {
                return GimbalMappingStyle.values()[v1];
            }
        }
        return gimbalMappingStyle0;
    }

    public int value() {
    }

    public static GimbalMappingStyle valueOf(String s) {
    }

    public static GimbalMappingStyle[] values() {
    }
}

