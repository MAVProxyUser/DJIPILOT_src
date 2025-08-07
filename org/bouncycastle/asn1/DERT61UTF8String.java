package org.bouncycastle.asn1;

import java.io.IOException;

public class DERT61UTF8String extends ASN1Primitive implements ASN1String {
    private byte[] string;

    public DERT61UTF8String(String s) {
    }

    public DERT61UTF8String(byte[] arr_b) {
        this.string = arr_b;
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
    }

    public static DERT61UTF8String getInstance(Object object0) {
    }

    public static DERT61UTF8String getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        ASN1Primitive aSN1Primitive0 = aSN1TaggedObject0.getObject();
        return (z) || ((aSN1Primitive0 instanceof DERT61String)) || ((aSN1Primitive0 instanceof DERT61UTF8String)) ? DERT61UTF8String.getInstance(aSN1Primitive0) : new DERT61UTF8String(ASN1OctetString.getInstance(aSN1Primitive0).getOctets());
    }

    public byte[] getOctets() {
    }

    @Override  // org.bouncycastle.asn1.ASN1String
    public String getString() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
    }

    @Override
    public String toString() {
    }
}

