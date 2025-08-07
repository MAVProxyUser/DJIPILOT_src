package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

public class DLSequence extends ASN1Sequence {
    private int bodyLength;

    public DLSequence() {
    }

    public DLSequence(ASN1Encodable aSN1Encodable0) {
    }

    public DLSequence(ASN1EncodableVector aSN1EncodableVector0) {
    }

    public DLSequence(ASN1Encodable[] arr_aSN1Encodable) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Sequence
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
        ASN1OutputStream aSN1OutputStream1 = aSN1OutputStream0.getDLSubStream();
        int v = this.getBodyLength();
        aSN1OutputStream0.write(0x30);
        aSN1OutputStream0.writeLength(v);
        Enumeration enumeration0 = this.getObjects();
        while(enumeration0.hasMoreElements()) {
            aSN1OutputStream1.writeObject(((ASN1Encodable)enumeration0.nextElement()));
        }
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

