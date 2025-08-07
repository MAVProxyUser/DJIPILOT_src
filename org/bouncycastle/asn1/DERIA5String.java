package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Arrays;

public class DERIA5String extends ASN1Primitive implements ASN1String {
    private final byte[] string;

    public DERIA5String(String s) {
    }

    public DERIA5String(String s, boolean z) {
    }

    DERIA5String(byte[] arr_b) {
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

    public static DERIA5String getInstance(Object object0) {
    }

    public static DERIA5String getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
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
    }

    public static boolean isIA5String(String s) {
    }

    @Override
    public String toString() {
    }
}

