package dji.keysdk;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class DiagnosticsKey extends DJIKey {
    @interface DiagnosticsParamKey {
    }

    public static final String SYSTEM_STATUS;

    private DiagnosticsKey(DJISDKCacheKey dJISDKCacheKey0) {
        super(dJISDKCacheKey0);
    }

    public static DiagnosticsKey create(String s) {
        return DiagnosticsKey.create(s, 0);
    }

    public static DiagnosticsKey create(String s, int v) {
    }

    private static DiagnosticsKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
    }
}

