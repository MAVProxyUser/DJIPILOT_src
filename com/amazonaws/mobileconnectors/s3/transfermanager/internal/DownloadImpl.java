package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.Download;
import com.amazonaws.mobileconnectors.s3.transfermanager.PersistableDownload;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import com.amazonaws.mobileconnectors.s3.transfermanager.exception.PauseException;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.S3Object;
import java.io.File;
import java.io.IOException;

public class DownloadImpl extends AbstractTransfer implements Download {
    private final PersistableDownload persistableDownload;
    S3Object s3Object;

    public DownloadImpl(String s, TransferProgress transferProgress0, ProgressListenerChain progressListenerChain0, S3Object s3Object0, TransferStateChangeListener transferStateChangeListener0, GetObjectRequest getObjectRequest0, File file0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Download
    public void abort() throws IOException {
    }

    public void abortWithoutNotifyingStateChangeListener() throws IOException {
    }

    private PersistableDownload captureDownloadState(GetObjectRequest getObjectRequest0, File file0) {
        return getObjectRequest0.getSSECustomerKey() == null ? new PersistableDownload(getObjectRequest0.getBucketName(), getObjectRequest0.getKey(), getObjectRequest0.getVersionId(), getObjectRequest0.getRange(), getObjectRequest0.getResponseHeaders(), getObjectRequest0.isRequesterPays(), file0.getAbsolutePath()) : null;
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Download
    public String getBucketName() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Download
    public String getKey() {
        return this.s3Object.getKey();
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Download
    public ObjectMetadata getObjectMetadata() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Download
    public PersistableDownload pause() throws PauseException {
    }

    public void setS3Object(S3Object s3Object0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.AbstractTransfer
    public void setState(TransferState transfer$TransferState0) {
    }
}

