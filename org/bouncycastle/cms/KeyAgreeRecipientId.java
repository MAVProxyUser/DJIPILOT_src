package org.bouncycastle.cms;

import java.math.BigInteger;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.selector.X509CertificateHolderSelector;

public class KeyAgreeRecipientId extends RecipientId {
    private X509CertificateHolderSelector baseSelector;

    public KeyAgreeRecipientId(X500Name x500Name0, BigInteger bigInteger0) {
    }

    public KeyAgreeRecipientId(X500Name x500Name0, BigInteger bigInteger0, byte[] arr_b) {
    }

    private KeyAgreeRecipientId(X509CertificateHolderSelector x509CertificateHolderSelector0) {
    }

    public KeyAgreeRecipientId(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.cms.RecipientId
    public Object clone() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public BigInteger getSerialNumber() {
    }

    public byte[] getSubjectKeyIdentifier() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }
}

