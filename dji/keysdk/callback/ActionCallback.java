package dji.keysdk.callback;

import dji.common.error.DJIError;

public interface ActionCallback {
    void onFailure(DJIError arg1);

    void onSuccess();
}

