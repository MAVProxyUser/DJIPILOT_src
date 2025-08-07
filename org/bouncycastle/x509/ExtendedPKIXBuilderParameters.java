package org.bouncycastle.x509;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.PKIXParameters;
import java.util.Collections;
import java.util.Set;
import org.bouncycastle.util.Selector;

public class ExtendedPKIXBuilderParameters extends ExtendedPKIXParameters {
    private Set excludedCerts;
    private int maxPathLength;

    public ExtendedPKIXBuilderParameters(Set set0, Selector selector0) throws InvalidAlgorithmParameterException {
    }

    @Override  // org.bouncycastle.x509.ExtendedPKIXParameters
    public Object clone() {
    }

    public Set getExcludedCerts() {
        return Collections.unmodifiableSet(this.excludedCerts);
    }

    @Override  // org.bouncycastle.x509.ExtendedPKIXParameters
    public static ExtendedPKIXParameters getInstance(PKIXParameters pKIXParameters0) {
    }

    public int getMaxPathLength() {
    }

    public void setExcludedCerts(Set set0) {
    }

    public void setMaxPathLength(int v) {
    }

    @Override  // org.bouncycastle.x509.ExtendedPKIXParameters
    protected void setParams(PKIXParameters pKIXParameters0) {
    }
}

