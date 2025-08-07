package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileDownload;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import java.io.IOException;
import java.util.Collection;

public class MultipleFileDownloadImpl extends MultipleFileTransfer implements MultipleFileDownload {
    private final String bucketName;
    private final String keyPrefix;

    public MultipleFileDownloadImpl(String s, TransferProgress transferProgress0, ProgressListenerChain progressListenerChain0, String s1, String s2, Collection collection0) {
        super(s, transferProgress0, progressListenerChain0, collection0);
        this.keyPrefix = s1;
        this.bucketName = s2;
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileDownload
    public void abort() throws IOException {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileDownload
    public String getBucketName() {
        return this.bucketName;
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileDownload
    public String getKeyPrefix() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.AbstractTransfer, com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public void waitForCompletion() throws AmazonClientException, AmazonServiceException, InterruptedException {
    }
}

