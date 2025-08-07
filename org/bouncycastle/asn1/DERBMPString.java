package org.bouncycastle.asn1;

import java.io.IOException;

public class DERBMPString extends ASN1Primitive implements ASN1String {
    private final char[] string;

    public DERBMPString(String s) {
    }

    DERBMPString(byte[] arr_b) {
    }

    DERBMPString(char[] arr_c) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    protected boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
    }

    public static DERBMPString getInstance(Object object0) {
    }

    public static DERBMPString getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        ASN1Primitive aSN1Primitive0 = aSN1TaggedObject0.getObject();
        return (z) || ((aSN1Primitive0 instanceof DERBMPString)) ? DERBMPString.getInstance(aSN1Primitive0) : new DERBMPString(ASN1OctetString.getInstance(aSN1Primitive0).getOctets());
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

