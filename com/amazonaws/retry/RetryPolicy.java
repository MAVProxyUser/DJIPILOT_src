package com.amazonaws.retry;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;

public final class RetryPolicy {
    public interface BackoffStrategy {
        public static final BackoffStrategy NO_DELAY;

        static {
        }

        long delayBeforeNextRetry(AmazonWebServiceRequest arg1, AmazonClientException arg2, int arg3);

        final class com.amazonaws.retry.RetryPolicy.BackoffStrategy.1 implements BackoffStrategy {
            @Override  // com.amazonaws.retry.RetryPolicy$BackoffStrategy
            public long delayBeforeNextRetry(AmazonWebServiceRequest amazonWebServiceRequest0, AmazonClientException amazonClientException0, int v) {
            }
        }

    }

    public interface RetryCondition {
        public static final RetryCondition NO_RETRY_CONDITION;

        static {
        }

        boolean shouldRetry(AmazonWebServiceRequest arg1, AmazonClientException arg2, int arg3);

        final class com.amazonaws.retry.RetryPolicy.RetryCondition.1 implements RetryCondition {
            @Override  // com.amazonaws.retry.RetryPolicy$RetryCondition
            public boolean shouldRetry(AmazonWebServiceRequest amazonWebServiceRequest0, AmazonClientException amazonClientException0, int v) {
            }
        }

    }

    private final BackoffStrategy backoffStrategy;
    private final boolean honorMaxErrorRetryInClientConfig;
    private final int maxErrorRetry;
    private final RetryCondition retryCondition;

    public RetryPolicy(RetryCondition retryPolicy$RetryCondition0, BackoffStrategy retryPolicy$BackoffStrategy0, int v, boolean z) {
    }

    public BackoffStrategy getBackoffStrategy() {
        return this.backoffStrategy;
    }

    public int getMaxErrorRetry() {
    }

    public RetryCondition getRetryCondition() {
        return this.retryCondition;
    }

    public boolean isMaxErrorRetryInClientConfigHonored() {
    }
}

