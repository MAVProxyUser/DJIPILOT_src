package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import java.util.Collection;
import java.util.concurrent.ExecutionException;

public abstract class AbstractTransfer implements Transfer {
    private final String description;
    protected TransferMonitor monitor;
    protected final ProgressListenerChain progressListenerChain;
    protected volatile TransferState state;
    protected final Collection stateChangeListeners;
    private final TransferProgress transferProgress;

    AbstractTransfer(String s, TransferProgress transferProgress0, ProgressListenerChain progressListenerChain0) {
    }

    AbstractTransfer(String s, TransferProgress transferProgress0, ProgressListenerChain progressListenerChain0, TransferStateChangeListener transferStateChangeListener0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public void addProgressListener(ProgressListener progressListener0) {
        synchronized(this) {
            this.progressListenerChain.addProgressListener(progressListener0);
        }
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public void addProgressListener(com.amazonaws.services.s3.model.ProgressListener progressListener0) {
    }

    public void addStateChangeListener(TransferStateChangeListener transferStateChangeListener0) {
        synchronized(this) {
            if(transferStateChangeListener0 != null) {
                this.stateChangeListeners.add(transferStateChangeListener0);
            }
        }
    }

    protected void fireProgressEvent(int v) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public String getDescription() {
    }

    public TransferMonitor getMonitor() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public TransferProgress getProgress() {
        return this.transferProgress;
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public TransferState getState() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public boolean isDone() {
    }

    public void notifyStateChangeListeners(TransferState transfer$TransferState0) {
        for(Object object0: this.stateChangeListeners) {
            ((TransferStateChangeListener)object0).transferStateChanged(this, transfer$TransferState0);
        }
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public void removeProgressListener(ProgressListener progressListener0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public void removeProgressListener(com.amazonaws.services.s3.model.ProgressListener progressListener0) {
    }

    public void removeStateChangeListener(TransferStateChangeListener transferStateChangeListener0) {
    }

    protected void rethrowExecutionException(ExecutionException executionException0) {
    }

    public void setMonitor(TransferMonitor transferMonitor0) {
        this.monitor = transferMonitor0;
    }

    public void setState(TransferState transfer$TransferState0) {
    }

    protected AmazonClientException unwrapExecutionException(ExecutionException executionException0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public void waitForCompletion() throws AmazonClientException, AmazonServiceException, InterruptedException {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public AmazonClientException waitForException() throws InterruptedException {
    }
}

