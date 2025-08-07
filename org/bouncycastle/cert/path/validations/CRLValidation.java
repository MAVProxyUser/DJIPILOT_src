package org.bouncycastle.cert.path.validations;

import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.path.CertPathValidation;
import org.bouncycastle.cert.path.CertPathValidationContext;
import org.bouncycastle.cert.path.CertPathValidationException;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;

public class CRLValidation implements CertPathValidation {
    private Store crls;
    private X500Name workingIssuerName;

    public CRLValidation(X500Name x500Name0, Store store0) {
    }

    static X500Name access$000(CRLValidation cRLValidation0) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    @Override  // org.bouncycastle.cert.path.CertPathValidation
    public void validate(CertPathValidationContext certPathValidationContext0, X509CertificateHolder x509CertificateHolder0) throws CertPathValidationException {

        class org.bouncycastle.cert.path.validations.CRLValidation.1 implements Selector {
            org.bouncycastle.cert.path.validations.CRLValidation.1(CRLValidation cRLValidation0) {
            }

            @Override  // org.bouncycastle.util.Selector
            public Object clone() {
            }

            @Override  // org.bouncycastle.util.Selector
            public boolean match(Object object0) {
            }
        }

    }
}

