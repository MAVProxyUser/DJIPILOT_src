package dji.keysdk;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class HealthManagerKey extends DJIKey {
    @interface HealthManagerParamKey {
    }

    public static final String FAULT_PUSH;
    public static final String SUBSCRIBE_HMS_MSG;
    public static final String UNSUBSCRIBE_HMS_MSG;

    HealthManagerKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static HealthManagerKey create(String s) {
        return HealthManagerKey.create(s, 0);
    }

    private static HealthManagerKey create(String s, int v) {
    }

    private static HealthManagerKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
        return new HealthManagerKey(dJISDKCacheKey0);
    }
}

