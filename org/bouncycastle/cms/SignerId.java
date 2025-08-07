package org.bouncycastle.cms;

import java.math.BigInteger;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.selector.X509CertificateHolderSelector;
import org.bouncycastle.util.Selector;

public class SignerId implements Selector {
    private X509CertificateHolderSelector baseSelector;

    public SignerId(X500Name x500Name0, BigInteger bigInteger0) {
    }

    public SignerId(X500Name x500Name0, BigInteger bigInteger0, byte[] arr_b) {
    }

    private SignerId(X509CertificateHolderSelector x509CertificateHolderSelector0) {
    }

    public SignerId(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
    }

    @Override
    public boolean equals(Object object0) {
        return (object0 instanceof SignerId) ? this.baseSelector.equals(((SignerId)object0).baseSelector) : false;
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

