package org.bouncycastle.cert.cmp;

import java.math.BigInteger;
import org.bouncycastle.asn1.cmp.CertStatus;
import org.bouncycastle.asn1.cmp.PKIStatusInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.DigestAlgorithmIdentifierFinder;
import org.bouncycastle.operator.DigestCalculatorProvider;

public class CertificateStatus {
    private CertStatus certStatus;
    private DigestAlgorithmIdentifierFinder digestAlgFinder;

    CertificateStatus(DigestAlgorithmIdentifierFinder digestAlgorithmIdentifierFinder0, CertStatus certStatus0) {
    }

    public BigInteger getCertRequestID() {
    }

    public PKIStatusInfo getStatusInfo() {
    }

    public boolean isVerified(X509CertificateHolder x509CertificateHolder0, DigestCalculatorProvider digestCalculatorProvider0) throws CMPException {
    }
}

