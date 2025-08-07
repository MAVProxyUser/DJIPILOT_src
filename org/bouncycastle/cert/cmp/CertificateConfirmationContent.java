package org.bouncycastle.cert.cmp;

import org.bouncycastle.asn1.cmp.CertConfirmContent;
import org.bouncycastle.operator.DigestAlgorithmIdentifierFinder;

public class CertificateConfirmationContent {
    private CertConfirmContent content;
    private DigestAlgorithmIdentifierFinder digestAlgFinder;

    public CertificateConfirmationContent(CertConfirmContent certConfirmContent0) {
    }

    public CertificateConfirmationContent(CertConfirmContent certConfirmContent0, DigestAlgorithmIdentifierFinder digestAlgorithmIdentifierFinder0) {
    }

    public CertificateStatus[] getStatusMessages() {
    }

    public CertConfirmContent toASN1Structure() {
    }
}

