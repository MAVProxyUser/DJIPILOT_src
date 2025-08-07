package com.dji.diagnostic.log.processor.upload.task;

import com.dji.diagnostic.log.processor.upload.callback.UploadProgressListener;
import java.io.File;

public interface UploadTask extends Runnable {
    String OQ();

    long OR();

    void Pg();

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgressListener arg1);

    File getFile();

    boolean isCanceled();
}

