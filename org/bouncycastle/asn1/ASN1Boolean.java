package org.bouncycastle.asn1;

import java.io.IOException;

public class ASN1Boolean extends ASN1Primitive {
    public static final ASN1Boolean FALSE;
    private static final byte[] FALSE_VALUE;
    public static final ASN1Boolean TRUE;
    private static final byte[] TRUE_VALUE;
    private final byte[] value;

    static {
        ASN1Boolean.TRUE_VALUE = new byte[]{-1};
        ASN1Boolean.FALSE_VALUE = new byte[]{0};
        ASN1Boolean.FALSE = new ASN1Boolean(false);
        ASN1Boolean.TRUE = new ASN1Boolean(true);
    }

    public ASN1Boolean(boolean z) {
        this.value = z ? ASN1Boolean.TRUE_VALUE : ASN1Boolean.FALSE_VALUE;
    }

    ASN1Boolean(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    protected boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
        return 3;
    }

    static ASN1Boolean fromOctetString(byte[] arr_b) {
    }

    public static ASN1Boolean getInstance(int v) {
    }

    public static ASN1Boolean getInstance(Object object0) {
    }

    public static ASN1Boolean getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public static ASN1Boolean getInstance(boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
        return false;
    }

    public boolean isTrue() {
    }

    @Override
    public String toString() {
    }
}

