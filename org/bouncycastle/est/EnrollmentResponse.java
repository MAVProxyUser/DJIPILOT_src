package org.bouncycastle.est;

import org.bouncycastle.util.Store;

public class EnrollmentResponse {
    private final long notBefore;
    private final ESTRequest requestToRetry;
    private final Source source;
    private final Store store;

    public EnrollmentResponse(Store store0, long v, ESTRequest eSTRequest0, Source source0) {
    }

    public boolean canRetry() {
        return this.notBefore < System.currentTimeMillis();
    }

    public long getNotBefore() {
    }

    public ESTRequest getRequestToRetry() {
    }

    public Object getSession() {
    }

    public Source getSource() {
    }

    public Store getStore() {
        return this.store;
    }

    public boolean isCompleted() {
    }
}

