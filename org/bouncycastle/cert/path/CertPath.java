package org.bouncycastle.cert.path;

import org.bouncycastle.cert.X509CertificateHolder;

public class CertPath {
    private final X509CertificateHolder[] certificates;

    public CertPath(X509CertificateHolder[] arr_x509CertificateHolder) {
    }

    private X509CertificateHolder[] copyArray(X509CertificateHolder[] arr_x509CertificateHolder) {
    }

    public CertPathValidationResult evaluate(CertPathValidation[] arr_certPathValidation) {
    }

    public X509CertificateHolder[] getCertificates() {
        return this.copyArray(this.certificates);
    }

    public int length() {
    }

    public CertPathValidationResult validate(CertPathValidation[] arr_certPathValidation) {
    }
}

