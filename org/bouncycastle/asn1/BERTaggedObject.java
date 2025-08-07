package org.bouncycastle.asn1;

import java.io.IOException;

public class BERTaggedObject extends ASN1TaggedObject {
    public BERTaggedObject(int v) {
    }

    public BERTaggedObject(int v, ASN1Encodable aSN1Encodable0) {
    }

    public BERTaggedObject(boolean z, int v, ASN1Encodable aSN1Encodable0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1TaggedObject
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
        if(!this.empty) {
            int v = this.obj.toASN1Primitive().encodedLength();
            return this.explicit ? StreamUtil.calculateTagLength(this.tagNo) + StreamUtil.calculateBodyLength(v) + v : StreamUtil.calculateTagLength(this.tagNo) + (v - 1);
        }
        return StreamUtil.calculateTagLength(this.tagNo) + 1;
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
    }
}

