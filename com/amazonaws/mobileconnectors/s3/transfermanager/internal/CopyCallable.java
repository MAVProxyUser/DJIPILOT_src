package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.logging.Log;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManagerConfiguration;
import com.amazonaws.mobileconnectors.s3.transfermanager.model.CopyResult;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CopyObjectRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

public class CopyCallable implements Callable {
    private final TransferManagerConfiguration configuration;
    private final CopyImpl copy;
    private final CopyObjectRequest copyObjectRequest;
    private final List futures;
    private static final Log log;
    private final ObjectMetadata metadata;
    private String multipartUploadId;
    private final ProgressListenerCallbackExecutor progressListenerChainCallbackExecutor;
    private final AmazonS3 s3;
    private final ExecutorService threadPool;

    static {
    }

    public CopyCallable(TransferManager transferManager0, ExecutorService executorService0, CopyImpl copyImpl0, CopyObjectRequest copyObjectRequest0, ObjectMetadata objectMetadata0, ProgressListenerChain progressListenerChain0) {
    }

    public CopyResult call() throws Exception {
        this.copy.setState(TransferState.InProgress);
        if(this.isMultipartCopy()) {
            this.fireProgressEvent(2);
            this.copyInParts();
            return null;
        }
        return this.copyInOneChunk();
    }

    @Override
    public Object call() throws Exception {
    }

    private CopyResult copyInOneChunk() {
    }

    private void copyInParts() throws Exception {
    }

    private void copyPartsInParallel(CopyPartRequestFactory copyPartRequestFactory0) {
    }

    private void fireProgressEvent(int v) {
    }

    List getFutures() {
        return this.futures;
    }

    String getMultipartUploadId() {
        return this.multipartUploadId;
    }

    private long getOptimalPartSize(long v) {
    }

    private String initiateMultipartUpload(CopyObjectRequest copyObjectRequest0) {
    }

    public boolean isMultipartCopy() {
    }

    private void populateMetadataWithEncryptionParams(ObjectMetadata objectMetadata0, ObjectMetadata objectMetadata1) {
        Map map0 = objectMetadata0.getUserMetadata();
        Map map1 = objectMetadata1.getUserMetadata();
        if(map0 != null) {
            if(map1 == null) {
                map1 = new HashMap();
                objectMetadata1.setUserMetadata(map1);
            }
            for(int v = 0; v < 9; ++v) {
                String s = new String[]{"x-amz-cek-alg", "x-amz-iv", "x-amz-key", "x-amz-key-v2", "x-amz-wrap-alg", "x-amz-tag-len", "x-amz-matdesc", "x-amz-unencrypted-content-length", "x-amz-unencrypted-content-md5"}[v];
                String s1 = (String)map0.get(s);
                if(s1 != null) {
                    map1.put(s, s1);
                }
            }
        }
    }
}

