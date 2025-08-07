package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileUpload;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import java.util.Collection;

public class MultipleFileUploadImpl extends MultipleFileTransfer implements MultipleFileUpload {
    private final String bucketName;
    private final String keyPrefix;

    public MultipleFileUploadImpl(String s, TransferProgress transferProgress0, ProgressListenerChain progressListenerChain0, String s1, String s2, Collection collection0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileUpload
    public String getBucketName() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileUpload
    public String getKeyPrefix() {
        return this.keyPrefix;
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.MultipleFileUpload
    public Collection getSubTransfers() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.AbstractTransfer, com.amazonaws.mobileconnectors.s3.transfermanager.Transfer
    public void waitForCompletion() throws AmazonClientException, AmazonServiceException, InterruptedException {
    }
}

