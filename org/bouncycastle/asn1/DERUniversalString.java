package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Arrays;

public class DERUniversalString extends ASN1Primitive implements ASN1String {
    private final byte[] string;
    private static final char[] table;

    static {
    }

    public DERUniversalString(byte[] arr_b) {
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

    public static DERUniversalString getInstance(Object object0) {
    }

    public static DERUniversalString getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        ASN1Primitive aSN1Primitive0 = aSN1TaggedObject0.getObject();
        return (z) || ((aSN1Primitive0 instanceof DERUniversalString)) ? DERUniversalString.getInstance(aSN1Primitive0) : new DERUniversalString(((ASN1OctetString)aSN1Primitive0).getOctets());
    }

    public byte[] getOctets() {
    }

    @Override  // org.bouncycastle.asn1.ASN1String
    public String getString() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
        return Arrays.hashCode(this.string);
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
    }

    @Override
    public String toString() {
    }
}

