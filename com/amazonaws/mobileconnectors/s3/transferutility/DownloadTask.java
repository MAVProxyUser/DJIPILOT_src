package com.amazonaws.mobileconnectors.s3.transferutility;

import com.amazonaws.logging.Log;
import com.amazonaws.services.s3.AmazonS3;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;

class DownloadTask implements Callable {
    private static final Log LOGGER;
    private static final int SIXTEEN_KB;
    private final TransferRecord download;
    private final AmazonS3 s3;
    private final TransferStatusUpdater updater;

    static {
    }

    public DownloadTask(TransferRecord transferRecord0, AmazonS3 amazonS30, TransferStatusUpdater transferStatusUpdater0) {
    }

    public Boolean call() {
    }

    @Override
    public Object call() throws Exception {
        return this.call();
    }

    private void saveToFile(InputStream inputStream0, File file0) {
    }
}

