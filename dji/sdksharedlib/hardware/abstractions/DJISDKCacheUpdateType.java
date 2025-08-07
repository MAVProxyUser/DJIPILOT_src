package dji.sdksharedlib.hardware.abstractions;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJISDKCacheUpdateType extends Enum {
    private static final DJISDKCacheUpdateType[] $VALUES;
    public static final enum DJISDKCacheUpdateType DYNAMIC;
    public static final enum DJISDKCacheUpdateType EVENT;
    public static final enum DJISDKCacheUpdateType USER_DRIVEN;
    public static final enum DJISDKCacheUpdateType Unknown;
    private int value;

    static {
    }

    private DJISDKCacheUpdateType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static DJISDKCacheUpdateType find(int v) {
        DJISDKCacheUpdateType dJISDKCacheUpdateType0 = DJISDKCacheUpdateType.Unknown;
        for(int v1 = 0; v1 < DJISDKCacheUpdateType.values().length; ++v1) {
            if(DJISDKCacheUpdateType.values()[v1]._equals(v)) {
                return DJISDKCacheUpdateType.values()[v1];
            }
        }
        return dJISDKCacheUpdateType0;
    }

    public int value() {
    }

    public static DJISDKCacheUpdateType valueOf(String s) {
    }

    public static DJISDKCacheUpdateType[] values() {
        return (DJISDKCacheUpdateType[])DJISDKCacheUpdateType.$VALUES.clone();
    }
}

