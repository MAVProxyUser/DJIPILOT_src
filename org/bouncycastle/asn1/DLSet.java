package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

public class DLSet extends ASN1Set {
    private int bodyLength;

    public DLSet() {
        this.bodyLength = -1;
    }

    public DLSet(ASN1Encodable aSN1Encodable0) {
    }

    public DLSet(ASN1EncodableVector aSN1EncodableVector0) {
    }

    public DLSet(ASN1Encodable[] arr_aSN1Encodable) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Set
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
    }

    private int getBodyLength() throws IOException {
        if(this.bodyLength < 0) {
            int v = 0;
            Enumeration enumeration0 = this.getObjects();
            while(enumeration0.hasMoreElements()) {
                v += ((ASN1Encodable)enumeration0.nextElement()).toASN1Primitive().toDLObject().encodedLength();
            }
            this.bodyLength = v;
        }
        return this.bodyLength;
    }
}

