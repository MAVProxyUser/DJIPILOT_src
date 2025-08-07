package dji.keysdk;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public abstract class DJIKey {
    @interface DJIParamKey {
    }

    public static final String CONNECTION;
    public static final String FIRMWARE_VERSION;
    static final int MAX_COMPONENT_INDEX;
    public static final String SERIAL_NUMBER;
    private final DJISDKCacheKey cacheKey;

    DJIKey(DJISDKCacheKey dJISDKCacheKey0) {
        this.cacheKey = dJISDKCacheKey0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    DJISDKCacheKey getCacheKey() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return this.getCacheKey().toString();
    }
}

