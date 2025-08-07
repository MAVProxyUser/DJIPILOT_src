package org.bouncycastle.cert.path;

import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.util.Memoable;

public class CertPathValidationContext implements Memoable {
    private Set criticalExtensions;
    private boolean endEntity;
    private Set handledExtensions;
    private int index;

    public CertPathValidationContext(Set set0) {
    }

    public void addHandledExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        this.handledExtensions.add(aSN1ObjectIdentifier0);
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    public Set getUnhandledCriticalExtensionOIDs() {
    }

    public boolean isEndEntity() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    public void setIsEndEntity(boolean z) {
    }
}

