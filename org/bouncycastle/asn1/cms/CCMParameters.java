package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.util.Arrays;

public class CCMParameters extends ASN1Object {
    private int icvLen;
    private byte[] nonce;

    private CCMParameters(ASN1Sequence aSN1Sequence0) {
    }

    public CCMParameters(byte[] arr_b, int v) {
    }

    public int getIcvLen() {
    }

    public static CCMParameters getInstance(Object object0) {
    }

    public byte[] getNonce() {
        return Arrays.clone(this.nonce);
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

