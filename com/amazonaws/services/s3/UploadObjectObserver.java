package com.amazonaws.services.s3;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.services.s3.internal.PartCreationEvent;
import com.amazonaws.services.s3.internal.S3DirectSpi;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.UploadObjectRequest;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.services.s3.model.UploadPartResult;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

public class UploadObjectObserver {
    private ExecutorService es;
    private final List futures;
    private UploadObjectRequest req;
    private AmazonS3 s3;
    private S3DirectSpi s3direct;
    private String uploadId;

    protected AmazonWebServiceRequest appendUserAgent(AmazonWebServiceRequest amazonWebServiceRequest0, String s) {
        amazonWebServiceRequest0.getRequestClientOptions().appendUserAgent(s);
        return amazonWebServiceRequest0;
    }

    protected AmazonS3 getAmazonS3() {
    }

    protected ExecutorService getExecutorService() {
    }

    public List getFutures() {
        return this.futures;
    }

    protected UploadObjectRequest getRequest() {
        return this.req;
    }

    protected S3DirectSpi getS3DirectSpi() {
    }

    protected String getUploadId() {
    }

    public UploadObjectObserver init(UploadObjectRequest uploadObjectRequest0, S3DirectSpi s3DirectSpi0, AmazonS3 amazonS30, ExecutorService executorService0) {
    }

    protected InitiateMultipartUploadRequest newInitiateMultipartUploadRequest(UploadObjectRequest uploadObjectRequest0) {
    }

    protected UploadPartRequest newUploadPartRequest(PartCreationEvent partCreationEvent0, File file0) {
    }

    public void onAbort() {
    }

    public CompleteMultipartUploadResult onCompletion(List list0) {
    }

    public void onPartCreate(PartCreationEvent partCreationEvent0) {

        class com.amazonaws.services.s3.UploadObjectObserver.1 implements Callable {
            final OnFileDelete val$fileDeleteObserver;
            final File val$part;
            final UploadPartRequest val$reqUploadPart;

            com.amazonaws.services.s3.UploadObjectObserver.1(UploadObjectObserver uploadObjectObserver0, UploadPartRequest uploadPartRequest0, File file0, OnFileDelete onFileDelete0) {
            }

            public UploadPartResult call() {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public String onUploadInitiation(UploadObjectRequest uploadObjectRequest0) {
    }

    protected UploadPartResult uploadPart(UploadPartRequest uploadPartRequest0) {
        return this.s3direct.uploadPart(uploadPartRequest0);
    }
}

