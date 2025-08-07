package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

class LazyEncodedSequence extends ASN1Sequence {
    private byte[] encoded;

    LazyEncodedSequence(byte[] arr_b) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Sequence
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
        byte[] arr_b = this.encoded;
        return arr_b == null ? super.toDLObject().encodedLength() : StreamUtil.calculateBodyLength(arr_b.length) + 1 + this.encoded.length;
    }

    @Override  // org.bouncycastle.asn1.ASN1Sequence
    public ASN1Encodable getObjectAt(int v) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Sequence
    public Enumeration getObjects() {
    }

    private void parse() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Sequence
    public int size() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Sequence
    ASN1Primitive toDERObject() {
        if(this.encoded != null) {
            this.parse();
        }
        return super.toDERObject();
    }

    @Override  // org.bouncycastle.asn1.ASN1Sequence
    ASN1Primitive toDLObject() {
    }
}

