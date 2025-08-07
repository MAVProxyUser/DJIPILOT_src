package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Strings;

public class DERNumericString extends ASN1Primitive implements ASN1String {
    private final byte[] string;

    public DERNumericString(String s) {
    }

    public DERNumericString(String s, boolean z) {
        if((z) && !DERNumericString.isNumericString(s)) {
            throw new IllegalArgumentException("string contains illegal characters");
        }
        this.string = Strings.toByteArray(s);
    }

    DERNumericString(byte[] arr_b) {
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

    public static DERNumericString getInstance(Object object0) {
    }

    public static DERNumericString getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public byte[] getOctets() {
    }

    @Override  // org.bouncycastle.asn1.ASN1String
    public String getString() {
        return Strings.fromByteArray(this.string);
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
    }

    public static boolean isNumericString(String s) {
    }

    @Override
    public String toString() {
        return this.getString();
    }
}

