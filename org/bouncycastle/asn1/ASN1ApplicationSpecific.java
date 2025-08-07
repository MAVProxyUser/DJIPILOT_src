package org.bouncycastle.asn1;

import java.io.IOException;

public abstract class ASN1ApplicationSpecific extends ASN1Primitive {
    protected final boolean isConstructed;
    protected final byte[] octets;
    protected final int tag;

    ASN1ApplicationSpecific(boolean z, int v, byte[] arr_b) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
        return StreamUtil.calculateTagLength(this.tag) + StreamUtil.calculateBodyLength(this.octets.length) + this.octets.length;
    }

    public int getApplicationTag() {
    }

    public byte[] getContents() {
    }

    public static ASN1ApplicationSpecific getInstance(Object object0) {
    }

    protected static int getLengthOfHeader(byte[] arr_b) {
    }

    public ASN1Primitive getObject() throws IOException {
    }

    public ASN1Primitive getObject(int v) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public boolean isConstructed() {
    }

    private byte[] replaceTagNumber(int v, byte[] arr_b) throws IOException {
    }
}

