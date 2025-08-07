package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import java.util.concurrent.Future;

public class DownloadMonitor implements TransferMonitor {
    private final DownloadImpl download;
    private final Future future;

    public DownloadMonitor(DownloadImpl downloadImpl0, Future future0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferMonitor
    public Future getFuture() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferMonitor
    public boolean isDone() {
    }
}

