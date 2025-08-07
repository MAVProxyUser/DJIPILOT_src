package com.amazonaws;

public class AbortedException extends AmazonClientException {
    private static final long serialVersionUID;

    public AbortedException() {
    }

    public AbortedException(String s) {
    }

    public AbortedException(String s, Throwable throwable0) {
    }

    public AbortedException(Throwable throwable0) {
    }

    @Override  // com.amazonaws.AmazonClientException
    public boolean isRetryable() {
    }
}

