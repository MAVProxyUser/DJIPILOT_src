package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.logging.Log;
import com.amazonaws.mobileconnectors.s3.transfermanager.PersistableUpload;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManagerConfiguration;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import com.amazonaws.mobileconnectors.s3.transfermanager.model.UploadResult;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.s3.model.UploadPartRequest;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;

public class UploadCallable implements Callable {
    private final TransferManagerConfiguration configuration;
    private final List eTagsToSkip;
    private final List futures;
    private final ProgressListenerChain listener;
    private static final Log log;
    private String multipartUploadId;
    private PersistableUpload persistableUpload;
    private final PutObjectRequest putObjectRequest;
    private final AmazonS3 s3;
    private final ExecutorService threadPool;
    private final TransferProgress transferProgress;
    private final UploadImpl upload;

    static {
    }

    public UploadCallable(TransferManager transferManager0, ExecutorService executorService0, UploadImpl uploadImpl0, PutObjectRequest putObjectRequest0, ProgressListenerChain progressListenerChain0, String s, TransferProgress transferProgress0) {
    }

    public UploadResult call() throws Exception {
    }

    @Override
    public Object call() throws Exception {
    }

    private void captureUploadStateIfPossible() {
    }

    private void fireProgressEvent(int v) {
    }

    List getETags() {
    }

    List getFutures() {
        return this.futures;
    }

    String getMultipartUploadId() {
    }

    private long getOptimalPartSize(boolean z) {
    }

    public PersistableUpload getPersistableUpload() {
    }

    private Map identifyExistingPartsForResume(String s) {
    }

    private String initiateMultipartUpload(PutObjectRequest putObjectRequest0, boolean z) {
    }

    public boolean isMultipartUpload() {
    }

    private void notifyPersistableTransferAvailability() {
    }

    void performAbortMultipartUpload() {
    }

    private UploadResult uploadInOneChunk() {
        PutObjectResult putObjectResult0 = this.s3.putObject(this.putObjectRequest);
        UploadResult uploadResult0 = new UploadResult();
        uploadResult0.setBucketName(this.putObjectRequest.getBucketName());
        uploadResult0.setKey(this.putObjectRequest.getKey());
        uploadResult0.setETag(putObjectResult0.getETag());
        uploadResult0.setVersionId(putObjectResult0.getVersionId());
        return uploadResult0;
    }

    private UploadResult uploadInParts() throws Exception {
    }

    private void uploadPartsInParallel(UploadPartRequestFactory uploadPartRequestFactory0, String s) {
    }

    private UploadResult uploadPartsInSeries(UploadPartRequestFactory uploadPartRequestFactory0) {
        ArrayList arrayList0 = new ArrayList();
        while(uploadPartRequestFactory0.hasMoreRequests()) {
            if(!this.threadPool.isShutdown()) {
                UploadPartRequest uploadPartRequest0 = uploadPartRequestFactory0.getNextUploadPartRequest();
                InputStream inputStream0 = uploadPartRequest0.getInputStream();
                if(inputStream0 != null && (inputStream0.markSupported())) {
                    if(uploadPartRequest0.getPartSize() >= 0x7FFFFFFFL) {
                        inputStream0.mark(0x7FFFFFFF);
                    }
                    else {
                        inputStream0.mark(((int)uploadPartRequest0.getPartSize()));
                    }
                }
                arrayList0.add(this.s3.uploadPart(uploadPartRequest0).getPartETag());
                continue;
            }
            throw new CancellationException("TransferManager has been shutdown");
        }
        CompleteMultipartUploadRequest completeMultipartUploadRequest0 = new CompleteMultipartUploadRequest(this.putObjectRequest.getBucketName(), this.putObjectRequest.getKey(), this.multipartUploadId, arrayList0);
        CompleteMultipartUploadResult completeMultipartUploadResult0 = this.s3.completeMultipartUpload(completeMultipartUploadRequest0);
        UploadResult uploadResult0 = new UploadResult();
        uploadResult0.setBucketName(completeMultipartUploadResult0.getBucketName());
        uploadResult0.setKey(completeMultipartUploadResult0.getKey());
        uploadResult0.setETag(completeMultipartUploadResult0.getETag());
        uploadResult0.setVersionId(completeMultipartUploadResult0.getVersionId());
        return uploadResult0;
    }
}

