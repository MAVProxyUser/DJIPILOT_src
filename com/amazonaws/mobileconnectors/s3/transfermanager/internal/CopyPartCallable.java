package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CopyPartRequest;
import com.amazonaws.services.s3.model.PartETag;
import java.util.concurrent.Callable;

public class CopyPartCallable implements Callable {
    private final CopyPartRequest request;
    private final AmazonS3 s3;

    public CopyPartCallable(AmazonS3 amazonS30, CopyPartRequest copyPartRequest0) {
    }

    public PartETag call() throws Exception {
    }

    @Override
    public Object call() throws Exception {
    }
}

