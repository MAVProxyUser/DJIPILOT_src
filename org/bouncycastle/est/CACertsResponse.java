package org.bouncycastle.est;

import org.bouncycastle.util.Store;

public class CACertsResponse {
    private Store crlHolderStore;
    private final ESTRequest requestToRetry;
    private final Source session;
    private final Store store;
    private final boolean trusted;

    public CACertsResponse(Store store0, Store store1, ESTRequest eSTRequest0, Source source0, boolean z) {
    }

    public Store getCertificateStore() {
        Store store0 = this.store;
        if(store0 != null) {
            return store0;
        }
        throw new IllegalStateException("Response has no certificates.");
    }

    public Store getCrlStore() {
    }

    public ESTRequest getRequestToRetry() {
    }

    public Object getSession() {
    }

    public boolean hasCRLs() {
        return this.crlHolderStore != null;
    }

    public boolean hasCertificates() {
    }

    public boolean isTrusted() {
    }
}

