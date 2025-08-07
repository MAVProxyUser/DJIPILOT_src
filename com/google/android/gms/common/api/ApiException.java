package com.google.android.gms.common.api;

public class ApiException extends Exception {
    protected final Status mStatus;

    public ApiException(Status status0) {
    }

    public int getStatusCode() {
    }

    public String getStatusMessage() {
    }
}

