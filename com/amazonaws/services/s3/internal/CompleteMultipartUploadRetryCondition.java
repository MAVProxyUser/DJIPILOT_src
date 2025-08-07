package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.retry.RetryPolicy.RetryCondition;
import com.amazonaws.services.s3.model.AmazonS3Exception;

public class CompleteMultipartUploadRetryCondition implements RetryCondition {
    private static final String ERROR_CODE;
    private static final int MAX_RETRY_ATTEMPTS;
    private static final String RETYABLE_ERROR_MESSAGE;
    private final int maxCompleteMultipartUploadRetries;

    public CompleteMultipartUploadRetryCondition() {
    }

    CompleteMultipartUploadRetryCondition(int v) {
    }

    @Override  // com.amazonaws.retry.RetryPolicy$RetryCondition
    public boolean shouldRetry(AmazonWebServiceRequest amazonWebServiceRequest0, AmazonClientException amazonClientException0, int v) {
    }

    boolean test(AmazonS3Exception amazonS3Exception0) {
    }
}

