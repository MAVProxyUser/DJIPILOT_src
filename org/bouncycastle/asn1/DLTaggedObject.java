package org.bouncycastle.asn1;

import java.io.IOException;

public class DLTaggedObject extends ASN1TaggedObject {
    private static final byte[] ZERO_BYTES;

    static {
    }

    public DLTaggedObject(boolean z, int v, ASN1Encodable aSN1Encodable0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1TaggedObject
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
        int v = 0xA0;
        if(!this.empty) {
            ASN1Primitive aSN1Primitive0 = this.obj.toASN1Primitive().toDLObject();
            if(this.explicit) {
                aSN1OutputStream0.writeTag(0xA0, this.tagNo);
                aSN1OutputStream0.writeLength(aSN1Primitive0.encodedLength());
                aSN1OutputStream0.writeObject(aSN1Primitive0);
                return;
            }
            if(!aSN1Primitive0.isConstructed()) {
                v = 0x80;
            }
            aSN1OutputStream0.writeTag(v, this.tagNo);
            aSN1OutputStream0.writeImplicitObject(aSN1Primitive0);
            return;
        }
        aSN1OutputStream0.writeEncoded(0xA0, this.tagNo, DLTaggedObject.ZERO_BYTES);
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
    }
}

