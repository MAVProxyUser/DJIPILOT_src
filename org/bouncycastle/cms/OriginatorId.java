package org.bouncycastle.cms;

import java.math.BigInteger;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Selector;

class OriginatorId implements Selector {
    private X500Name issuer;
    private BigInteger serialNumber;
    private byte[] subjectKeyId;

    public OriginatorId(X500Name x500Name0, BigInteger bigInteger0) {
    }

    public OriginatorId(X500Name x500Name0, BigInteger bigInteger0, byte[] arr_b) {
    }

    public OriginatorId(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof OriginatorId) ? false : (Arrays.areEqual(this.subjectKeyId, ((OriginatorId)object0).subjectKeyId)) && (this.equalsObj(this.serialNumber, ((OriginatorId)object0).serialNumber)) && (this.equalsObj(this.issuer, ((OriginatorId)object0).issuer));
    }

    private boolean equalsObj(Object object0, Object object1) {
    }

    public X500Name getIssuer() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }

    private void setIssuerAndSerial(X500Name x500Name0, BigInteger bigInteger0) {
    }

    private void setSubjectKeyID(byte[] arr_b) {
    }
}

