package dji.sdksharedlib.listener;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public interface DJIParamAccessListener {
    void onValueChange(DJISDKCacheKey arg1, DJISDKCacheParamValue arg2, DJISDKCacheParamValue arg3);
}

