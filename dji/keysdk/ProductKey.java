package dji.keysdk;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class ProductKey extends DJIKey {
    @interface ProductParamKey {
    }

    public static final String COMPONENT_KEY;
    public static final String CONNECTION;
    public static final String FIRMWARE_PACKAGE_VERSION;
    public static final String HAS_REMOTE_CONTROLLER;
    public static final String IS_OSMO;
    public static final String MODEL_NAME;

    private ProductKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static ProductKey create(String s) {
    }

    private static ProductKey create(String s, int v) {
    }

    private static ProductKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
    }
}

