package org.bouncycastle.asn1;

import java.io.IOException;

public abstract class ASN1Null extends ASN1Primitive {
    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
        return (aSN1Primitive0 instanceof ASN1Null);
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    abstract void encode(ASN1OutputStream arg1) throws IOException;

    public static ASN1Null getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

