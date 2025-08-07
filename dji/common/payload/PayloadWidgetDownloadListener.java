package dji.common.payload;

import dji.common.error.DJIError;

public interface PayloadWidgetDownloadListener {
    void onDataDownloadSuccess(Object arg1);

    void onFailure(DJIError arg1);

    void onProgress(int arg1);

    void onSuccess();
}

