package dji.sdk.accessory.speaker;

import dji.common.error.DJIError;

public interface TransmissionListener {
    void lg(int arg1);

    void onFailure(DJIError arg1);

    void onProgress(int arg1);

    void onStart();
}

