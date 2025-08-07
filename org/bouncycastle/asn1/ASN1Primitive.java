package org.bouncycastle.asn1;

import java.io.IOException;

public abstract class ASN1Primitive extends ASN1Object {
    abstract boolean asn1Equals(ASN1Primitive arg1);

    abstract void encode(ASN1OutputStream arg1) throws IOException;

    abstract int encodedLength() throws IOException;

    @Override  // org.bouncycastle.asn1.ASN1Object
    public final boolean equals(Object object0) {
    }

    public static ASN1Primitive fromByteArray(byte[] arr_b) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public abstract int hashCode();

    abstract boolean isConstructed();

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    ASN1Primitive toDERObject() {
    }

    ASN1Primitive toDLObject() {
    }
}

