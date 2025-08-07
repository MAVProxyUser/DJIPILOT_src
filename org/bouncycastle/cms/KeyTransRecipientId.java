package org.bouncycastle.cms;

import java.math.BigInteger;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.selector.X509CertificateHolderSelector;

public class KeyTransRecipientId extends RecipientId {
    private X509CertificateHolderSelector baseSelector;

    public KeyTransRecipientId(X500Name x500Name0, BigInteger bigInteger0) {
    }

    public KeyTransRecipientId(X500Name x500Name0, BigInteger bigInteger0, byte[] arr_b) {
    }

    private KeyTransRecipientId(X509CertificateHolderSelector x509CertificateHolderSelector0) {
    }

    public KeyTransRecipientId(byte[] arr_b) {
        this(null, null, arr_b);
    }

    @Override  // org.bouncycastle.cms.RecipientId
    public Object clone() {
        return new KeyTransRecipientId(this.baseSelector);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public X500Name getIssuer() {
    }

    public BigInteger getSerialNumber() {
        return this.baseSelector.getSerialNumber();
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

