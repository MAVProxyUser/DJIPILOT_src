package org.bouncycastle.asn1;

import java.io.IOException;

public class DERPrintableString extends ASN1Primitive implements ASN1String {
    private final byte[] string;

    public DERPrintableString(String s) {
        this(s, false);
    }

    public DERPrintableString(String s, boolean z) {
    }

    DERPrintableString(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
        aSN1OutputStream0.writeEncoded(19, this.string);
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
    }

    public static DERPrintableString getInstance(Object object0) {
    }

    public static DERPrintableString getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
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
        return false;
    }

    public static boolean isPrintableString(String s) {
    }

    @Override
    public String toString() {
    }
}

