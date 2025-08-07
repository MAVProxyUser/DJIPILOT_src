package org.bouncycastle.jce;

import java.security.cert.CertStoreParameters;
import java.util.Collection;

public class MultiCertStoreParameters implements CertStoreParameters {
    private Collection certStores;
    private boolean searchAllStores;

    public MultiCertStoreParameters(Collection collection0) {
    }

    public MultiCertStoreParameters(Collection collection0, boolean z) {
    }

    @Override
    public Object clone() {
    }

    public Collection getCertStores() {
    }

    public boolean getSearchAllStores() {
    }
}

