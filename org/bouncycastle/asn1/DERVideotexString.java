package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Arrays;

public class DERVideotexString extends ASN1Primitive implements ASN1String {
    private final byte[] string;

    public DERVideotexString(byte[] arr_b) {
        this.string = Arrays.clone(arr_b);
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

    public static DERVideotexString getInstance(Object object0) {
    }

    public static DERVideotexString getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        ASN1Primitive aSN1Primitive0 = aSN1TaggedObject0.getObject();
        return (z) || ((aSN1Primitive0 instanceof DERVideotexString)) ? DERVideotexString.getInstance(aSN1Primitive0) : new DERVideotexString(((ASN1OctetString)aSN1Primitive0).getOctets());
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
}

