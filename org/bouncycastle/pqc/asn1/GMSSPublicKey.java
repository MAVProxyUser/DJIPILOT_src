package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class GMSSPublicKey extends ASN1Object {
    private byte[] publicKey;
    private ASN1Integer version;

    private GMSSPublicKey(ASN1Sequence aSN1Sequence0) {
    }

    public GMSSPublicKey(byte[] arr_b) {
    }

    public static GMSSPublicKey getInstance(Object object0) {
        if((object0 instanceof GMSSPublicKey)) {
            return (GMSSPublicKey)object0;
        }
        return object0 == null ? null : new GMSSPublicKey(ASN1Sequence.getInstance(object0));
    }

    public byte[] getPublicKey() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

