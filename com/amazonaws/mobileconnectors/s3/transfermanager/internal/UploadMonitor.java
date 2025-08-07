package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.logging.Log;
import com.amazonaws.mobileconnectors.s3.transfermanager.PauseResult;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManagerConfiguration;
import com.amazonaws.mobileconnectors.s3.transfermanager.model.UploadResult;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.PutObjectRequest;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;

public class UploadMonitor implements TransferMonitor, Callable {
    private final TransferManagerConfiguration configuration;
    private final List futures;
    private boolean isUploadDone;
    private static final Log log;
    private final UploadCallable multipartUploadCallable;
    private Future nextFuture;
    private int pollInterval;
    private final ProgressListenerCallbackExecutor progressListenerChainCallbackExecutor;
    private final PutObjectRequest putObjectRequest;
    private final AmazonS3 s3;
    private final ExecutorService threadPool;
    private ScheduledExecutorService timedThreadPool;
    private final UploadImpl transfer;
    private String uploadId;

    static {
    }

    public UploadMonitor(TransferManager transferManager0, UploadImpl uploadImpl0, ExecutorService executorService0, UploadCallable uploadCallable0, PutObjectRequest putObjectRequest0, ProgressListenerChain progressListenerChain0) {
    }

    static ExecutorService access$000(UploadMonitor uploadMonitor0) {
    }

    static void access$100(UploadMonitor uploadMonitor0, Future future0) {
        uploadMonitor0.setNextFuture(future0);
    }

    public UploadResult call() throws Exception {
        try {
            return this.uploadId == null ? this.upload() : this.poll();
        }
        catch(CancellationException unused_ex) {
            this.transfer.setState(TransferState.Canceled);
            this.fireProgressEvent(16);
            throw new AmazonClientException("Upload canceled");
        }
        catch(Exception exception0) {
            this.transfer.setState(TransferState.Failed);
            this.fireProgressEvent(8);
            throw exception0;
        }
    }

    @Override
    public Object call() throws Exception {
        return this.call();
    }

    private void cancelFutures() {
    }

    private List collectPartETags() {
    }

    private UploadResult completeMultipartUpload() {
    }

    private void fireProgressEvent(int v) {
        if(this.progressListenerChainCallbackExecutor == null) {
            return;
        }
        ProgressEvent progressEvent0 = new ProgressEvent(0L);
        progressEvent0.setEventCode(v);
        this.progressListenerChainCallbackExecutor.progressChanged(progressEvent0);
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferMonitor
    public Future getFuture() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.nextFuture;
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferMonitor
    public boolean isDone() {
    }

    private void markAllDone() {
    }

    PauseResult pause(boolean z) {
    }

    void performAbort() {
    }

    private UploadResult poll() throws InterruptedException {
        for(Object object0: this.futures) {
            if(((Future)object0).isDone()) {
                continue;
            }
            this.reschedule();
            return null;
        }
        for(Object object1: this.futures) {
            if(!((Future)object1).isCancelled()) {
                continue;
            }
            throw new CancellationException();
        }
        return this.completeMultipartUpload();
    }

    private void reschedule() {

        class com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadMonitor.1 implements Callable {
            com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadMonitor.1(UploadMonitor uploadMonitor0) {
            }

            public UploadResult call() throws Exception {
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
        this.timedThreadPool = scheduledExecutorService0;
    }

    private UploadResult upload() throws Exception, InterruptedException {
    }

    private void uploadComplete() {
    }
}

