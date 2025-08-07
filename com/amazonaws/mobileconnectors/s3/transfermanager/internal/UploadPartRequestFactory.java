package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.SSECustomerKey;
import com.amazonaws.services.s3.model.UploadPartRequest;
import java.io.File;

public class UploadPartRequestFactory {
    private final String bucketName;
    private final File file;
    private final String key;
    private long offset;
    private final long optimalPartSize;
    private int partNumber;
    private final PutObjectRequest putObjectRequest;
    private long remainingBytes;
    private SSECustomerKey sseCustomerKey;
    private final String uploadId;

    public UploadPartRequestFactory(PutObjectRequest putObjectRequest0, String s, long v) {
    }

    public UploadPartRequest getNextUploadPartRequest() {
    }

    public boolean hasMoreRequests() {
    }
}

