package org.bouncycastle.asn1.eac;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class UnsignedInteger extends ASN1Object {
    private int tagNo;
    private BigInteger value;

    public UnsignedInteger(int v, BigInteger bigInteger0) {
    }

    private UnsignedInteger(ASN1TaggedObject aSN1TaggedObject0) {
        this.tagNo = aSN1TaggedObject0.getTagNo();
        this.value = new BigInteger(1, ASN1OctetString.getInstance(aSN1TaggedObject0, false).getOctets());
    }

    private byte[] convertValue() {
    }

    public static UnsignedInteger getInstance(Object object0) {
    }

    public int getTagNo() {
    }

    public BigInteger getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

