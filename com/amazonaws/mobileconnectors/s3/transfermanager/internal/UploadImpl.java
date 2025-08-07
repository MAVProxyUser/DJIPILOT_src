package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.PauseResult;
import com.amazonaws.mobileconnectors.s3.transfermanager.PersistableUpload;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import com.amazonaws.mobileconnectors.s3.transfermanager.Upload;
import com.amazonaws.mobileconnectors.s3.transfermanager.exception.PauseException;
import com.amazonaws.mobileconnectors.s3.transfermanager.model.UploadResult;

public class UploadImpl extends AbstractTransfer implements Upload {
    public UploadImpl(String s, TransferProgress transferProgress0, ProgressListenerChain progressListenerChain0, TransferStateChangeListener transferStateChangeListener0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Upload
    public void abort() {
    }

    private PauseResult pause(boolean z) throws AmazonClientException {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Upload
    public PersistableUpload pause() throws PauseException {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Upload
    public PauseResult tryPause(boolean z) {
        return this.pause(z);
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Upload
    public UploadResult waitForUploadResult() throws AmazonClientException, AmazonServiceException, InterruptedException {
    }
}

