package dji.sdksharedlib.listener;

import dji.common.error.DJIError;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public interface DJIGetCallback {
    void onFails(DJIError arg1);

    void onSuccess(DJISDKCacheParamValue arg1);
}

