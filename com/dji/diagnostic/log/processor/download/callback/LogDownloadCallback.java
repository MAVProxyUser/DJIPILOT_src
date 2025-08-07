package com.dji.diagnostic.log.processor.download.callback;

import com.dji.diagnostic.log.processor.download.task.DownloadTask;
import dji.common.error.DJIError;

public interface LogDownloadCallback {
    void Uuuuuuuuu(int arg1, int arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask arg1);

    void onDownloadFailed(DJIError arg1);

    void onDownloadSuccess();
}

