package dji.sdksharedlib.listener;

import dji.common.error.DJIError;

public interface DJISetCallback {
    void onFails(DJIError arg1);

    void onSuccess();
}

