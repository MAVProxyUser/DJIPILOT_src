package org.bouncycastle.pkix;

import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.RecipientId;

public class PKIXIdentity {
    private final X509CertificateHolder[] certificateHolders;
    private final PrivateKeyInfo privateKeyInfo;

    public PKIXIdentity(PrivateKeyInfo privateKeyInfo0, X509CertificateHolder[] arr_x509CertificateHolder) {
    }

    public X509CertificateHolder getCertificate() {
    }

    public PrivateKeyInfo getPrivateKeyInfo() {
    }

    public RecipientId getRecipientId() {
    }

    private byte[] getSubjectKeyIdentifier() {
    }
}

