package org.bouncycastle.cert.selector;

import java.math.BigInteger;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.util.Selector;

public class X509CertificateHolderSelector implements Selector {
    private X500Name issuer;
    private BigInteger serialNumber;
    private byte[] subjectKeyId;

    public X509CertificateHolderSelector(X500Name x500Name0, BigInteger bigInteger0) {
        this(x500Name0, bigInteger0, null);
    }

    public X509CertificateHolderSelector(X500Name x500Name0, BigInteger bigInteger0, byte[] arr_b) {
    }

    public X509CertificateHolderSelector(byte[] arr_b) {
        this(null, null, arr_b);
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    private boolean equalsObj(Object object0, Object object1) {
    }

    public X500Name getIssuer() {
    }

    public BigInteger getSerialNumber() {
        return this.serialNumber;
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

