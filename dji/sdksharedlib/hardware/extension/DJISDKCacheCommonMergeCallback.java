package dji.sdksharedlib.hardware.extension;

import dji.common.error.DJIError;

public interface DJISDKCacheCommonMergeCallback {
    void onFailure(DJIError arg1);

    void onSuccess(Object arg1);
}

