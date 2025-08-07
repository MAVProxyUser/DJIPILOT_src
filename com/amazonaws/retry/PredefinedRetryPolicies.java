package com.amazonaws.retry;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import java.util.Random;

public class PredefinedRetryPolicies {
    static final class SDKDefaultBackoffStrategy implements BackoffStrategy {
        private final int baseDelayMs;
        private final int maxDelayMs;
        private final Random random;

        private SDKDefaultBackoffStrategy(int v, int v1) {
            this.random = new Random();
            this.baseDelayMs = v;
            this.maxDelayMs = v1;
        }

        SDKDefaultBackoffStrategy(int v, int v1, com.amazonaws.retry.PredefinedRetryPolicies.1 predefinedRetryPolicies$10) {
        }

        @Override  // com.amazonaws.retry.RetryPolicy$BackoffStrategy
        public final long delayBeforeNextRetry(AmazonWebServiceRequest amazonWebServiceRequest0, AmazonClientException amazonClientException0, int v) {
        }
    }

    public static class SDKDefaultRetryCondition implements RetryCondition {
        @Override  // com.amazonaws.retry.RetryPolicy$RetryCondition
        public boolean shouldRetry(AmazonWebServiceRequest amazonWebServiceRequest0, AmazonClientException amazonClientException0, int v) {
        }
    }

    private static final int BASE_DELAY_IN_MILLISECONDS;
    public static final RetryPolicy DEFAULT;
    public static final BackoffStrategy DEFAULT_BACKOFF_STRATEGY;
    public static final int DEFAULT_MAX_ERROR_RETRY;
    public static final RetryCondition DEFAULT_RETRY_CONDITION;
    public static final RetryPolicy DYNAMODB_DEFAULT;
    public static final int DYNAMODB_DEFAULT_MAX_ERROR_RETRY;
    private static final int MAX_BACKOFF_IN_MILLISECONDS;
    public static final RetryPolicy NO_RETRY_POLICY;

    static {
        PredefinedRetryPolicies.NO_RETRY_POLICY = new RetryPolicy(RetryCondition.NO_RETRY_CONDITION, BackoffStrategy.NO_DELAY, 0, false);
        PredefinedRetryPolicies.DEFAULT_RETRY_CONDITION = new SDKDefaultRetryCondition();
        PredefinedRetryPolicies.DEFAULT_BACKOFF_STRATEGY = new SDKDefaultBackoffStrategy(100, 20000, null);
        PredefinedRetryPolicies.DEFAULT = PredefinedRetryPolicies.getDefaultRetryPolicy();
        PredefinedRetryPolicies.DYNAMODB_DEFAULT = PredefinedRetryPolicies.getDynamoDBDefaultRetryPolicy();
    }

    public static RetryPolicy getDefaultRetryPolicy() {
        return new RetryPolicy(PredefinedRetryPolicies.DEFAULT_RETRY_CONDITION, PredefinedRetryPolicies.DEFAULT_BACKOFF_STRATEGY, 3, true);
    }

    public static RetryPolicy getDefaultRetryPolicyWithCustomMaxRetries(int v) {
    }

    public static RetryPolicy getDynamoDBDefaultRetryPolicy() {
    }

    public static RetryPolicy getDynamoDBDefaultRetryPolicyWithCustomMaxRetries(int v) {
    }

    class com.amazonaws.retry.PredefinedRetryPolicies.1 {
    }

}

