package com.google.android.datatransport.runtime.backends;

final class AutoValue_BackendResponse extends BackendResponse {
    private final long nextRequestWaitMillis;
    private final Status status;

    AutoValue_BackendResponse(Status backendResponse$Status0, long v) {
        if(backendResponse$Status0 != null) {
            this.status = backendResponse$Status0;
            this.nextRequestWaitMillis = v;
            return;
        }
        throw new NullPointerException("Null status");
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.android.datatransport.runtime.backends.BackendResponse
    public long getNextRequestWaitMillis() {
    }

    @Override  // com.google.android.datatransport.runtime.backends.BackendResponse
    public Status getStatus() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return "BackendResponse{status=" + this.status + ", nextRequestWaitMillis=" + this.nextRequestWaitMillis + "}";
    }
}

