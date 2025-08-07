package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.services.s3.model.CopyObjectRequest;
import com.amazonaws.services.s3.model.CopyPartRequest;

public class CopyPartRequestFactory {
    private final CopyObjectRequest copyObjectRequest;
    private long offset;
    private final long optimalPartSize;
    private int partNumber;
    private long remainingBytes;
    private final String uploadId;

    public CopyPartRequestFactory(CopyObjectRequest copyObjectRequest0, String s, long v, long v1) {
    }

    public CopyPartRequest getNextCopyPartRequest() {
    }

    public boolean hasMoreRequests() {
    }

    private void setOtherMetadataInRequest(CopyPartRequest copyPartRequest0) {
    }
}

