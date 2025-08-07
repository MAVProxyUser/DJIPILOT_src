package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager;
import com.amazonaws.mobileconnectors.s3.transfermanager.model.CopyResult;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CopyObjectRequest;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;

public class CopyMonitor implements TransferMonitor, Callable {
    private final CopyObjectRequest copyObjectRequest;
    private final List futures;
    private boolean isCopyDone;
    private final CopyCallable multipartCopyCallable;
    private Future nextFuture;
    private int pollInterval;
    private final ProgressListenerCallbackExecutor progressListenerChainCallbackExecutor;
    private final AmazonS3 s3;
    private final ExecutorService threadPool;
    private ScheduledExecutorService timedThreadPool;
    private final CopyImpl transfer;
    private String uploadId;

    public CopyMonitor(TransferManager transferManager0, CopyImpl copyImpl0, ExecutorService executorService0, CopyCallable copyCallable0, CopyObjectRequest copyObjectRequest0, ProgressListenerChain progressListenerChain0) {
    }

    static ExecutorService access$000(CopyMonitor copyMonitor0) {
    }

    static void access$100(CopyMonitor copyMonitor0, Future future0) {
    }

    public CopyResult call() throws Exception {
    }

    @Override
    public Object call() throws Exception {
    }

    private List collectPartETags() {
    }

    private CopyResult completeMultipartUpload() {
    }

    private CopyResult copy() throws Exception, InterruptedException {
    }

    private void copyComplete() {
    }

    private void fireProgressEvent(int v) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferMonitor
    public Future getFuture() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferMonitor
    public boolean isDone() {
    }

    private void markAllDone() {
    }

    private CopyResult poll() throws InterruptedException {
    }

    private void reschedule() {

        class com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyMonitor.1 implements Callable {
            com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyMonitor.1(CopyMonitor copyMonitor0) {
            }

            public CopyResult call() throws Exception {
            }

            @Override
            public Object call() throws Exception {
                return this.call();
            }
        }

    }

    private void setNextFuture(Future future0) {
    }

    public void setTimedThreadPool(ScheduledExecutorService scheduledExecutorService0) {
    }
}

