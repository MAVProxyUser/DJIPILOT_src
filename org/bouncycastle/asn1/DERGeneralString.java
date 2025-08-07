package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Arrays;

public class DERGeneralString extends ASN1Primitive implements ASN1String {
    private final byte[] string;

    public DERGeneralString(String s) {
    }

    DERGeneralString(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
        return (aSN1Primitive0 instanceof DERGeneralString) ? Arrays.areEqual(this.string, ((DERGeneralString)aSN1Primitive0).string) : false;
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
        return StreamUtil.calculateBodyLength(this.string.length) + 1 + this.string.length;
    }

    public static DERGeneralString getInstance(Object object0) {
    }

    public static DERGeneralString getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public byte[] getOctets() {
        return Arrays.clone(this.string);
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

    @Override
    public String toString() {
    }
}

