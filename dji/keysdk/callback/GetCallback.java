package dji.keysdk.callback;

import dji.common.error.DJIError;

public interface GetCallback {
    void onFailure(DJIError arg1);

    void onSuccess(Object arg1);
}

