package dji.sdk.battery;

import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class BatteryAggregation {
    private static final String TAG;
    private static BatteryAggregation batteryAggregation;
    private static final DJIParamAccessListener lDm;

    static {
    }

    static BatteryAggregation dMZ() {
    }

    public void destroy() {
    }

    public static BatteryAggregation getInstance() {
    }

    public void registerListener() {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryAggregation.lDm, new String[]{"AggregationState"});
    }

    public void unregisterListener() {
    }

    final class dji.sdk.battery.BatteryAggregation.1 implements DJIParamAccessListener {
        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

