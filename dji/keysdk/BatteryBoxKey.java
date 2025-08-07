package dji.keysdk;

import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class BatteryBoxKey extends DJIKey {
    @interface BatteryBoxParamKey {
    }

    @interface BigBatteryParamKey {
    }

    @interface SmallBatteryParamKey {
    }

    public static final String BIG_CAPACITY;
    public static final String BIG_ROUTE_INDEX;
    public static final String BIG_STATE;
    public static final String BOX_STATE;
    public static final String BOX_TYPE;
    public static final String SMALL_CAPACITY;
    public static final String SMALL_STATE;

    private BatteryBoxKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static BatteryBoxKey create(String s) {
    }

    private static BatteryBoxKey create(String s, int v) {
    }

    public static BatteryBoxKey createBigBatteryKey(String s, int v) {
    }

    public static BatteryBoxKey createSmallBatteryKey(String s, int v) {
        return BatteryBoxKey.createWithCacheKey(KeyHelper.getSmallBatteryKey(v, s));
    }

    private static BatteryBoxKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
    }
}

