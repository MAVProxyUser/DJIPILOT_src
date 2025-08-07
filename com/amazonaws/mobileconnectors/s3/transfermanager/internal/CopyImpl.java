package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.Copy;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import com.amazonaws.mobileconnectors.s3.transfermanager.model.CopyResult;

public class CopyImpl extends AbstractTransfer implements Copy {
    public CopyImpl(String s, TransferProgress transferProgress0, ProgressListenerChain progressListenerChain0, TransferStateChangeListener transferStateChangeListener0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.Copy
    public CopyResult waitForCopyResult() throws AmazonClientException, AmazonServiceException, InterruptedException {
    }
}

