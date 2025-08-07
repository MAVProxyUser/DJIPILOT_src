package dji.sdksharedlib.listener;

import dji.common.error.DJIError;

public interface DJIActionCallback {
    void onFails(DJIError arg1);

    void onSuccess(Object arg1);
}

