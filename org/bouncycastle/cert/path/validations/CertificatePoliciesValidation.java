package org.bouncycastle.cert.path.validations;

import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.path.CertPathValidation;
import org.bouncycastle.cert.path.CertPathValidationContext;
import org.bouncycastle.cert.path.CertPathValidationException;
import org.bouncycastle.util.Memoable;

public class CertificatePoliciesValidation implements CertPathValidation {
    private int explicitPolicy;
    private int inhibitAnyPolicy;
    private int policyMapping;

    CertificatePoliciesValidation(int v) {
    }

    CertificatePoliciesValidation(int v, boolean z, boolean z1, boolean z2) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    private int countDown(int v) {
        return v == 0 ? 0 : v - 1;
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    @Override  // org.bouncycastle.cert.path.CertPathValidation
    public void validate(CertPathValidationContext certPathValidationContext0, X509CertificateHolder x509CertificateHolder0) throws CertPathValidationException {
    }
}

