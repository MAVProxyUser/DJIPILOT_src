package com.amazonaws;

public class AmazonClientException extends RuntimeException {
    private static final long serialVersionUID;

    public AmazonClientException(String s) {
    }

    public AmazonClientException(String s, Throwable throwable0) {
    }

    public AmazonClientException(Throwable throwable0) {
        super(throwable0);
    }

    public boolean isRetryable() {
    }
}

