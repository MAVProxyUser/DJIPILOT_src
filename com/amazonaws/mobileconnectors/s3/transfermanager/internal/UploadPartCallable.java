package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.PartETag;
import com.amazonaws.services.s3.model.UploadPartRequest;
import java.util.concurrent.Callable;

public class UploadPartCallable implements Callable {
    private final UploadPartRequest request;
    private final AmazonS3 s3;

    public UploadPartCallable(AmazonS3 amazonS30, UploadPartRequest uploadPartRequest0) {
    }

    public PartETag call() throws Exception {
        return this.s3.uploadPart(this.request).getPartETag();
    }

    @Override
    public Object call() throws Exception {
    }
}

