package com.amazonaws.mobileconnectors.s3.transfermanager.exception;

import com.amazonaws.AmazonClientException;
import com.amazonaws.mobileconnectors.s3.transfermanager.PauseStatus;

public class PauseException extends AmazonClientException {
    private static final long serialVersionUID;
    private final PauseStatus status;

    public PauseException(PauseStatus pauseStatus0) {
        super("Failed to pause operation; status=" + pauseStatus0);
        if(pauseStatus0 != null && pauseStatus0 != PauseStatus.SUCCESS) {
            this.status = pauseStatus0;
            return;
        }
        throw new IllegalArgumentException();
    }

    public PauseStatus getPauseStatus() {
    }

    @Override  // com.amazonaws.AmazonClientException
    public boolean isRetryable() {
        return false;
    }
}

