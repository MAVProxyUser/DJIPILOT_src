package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class PKIMessages extends ASN1Object {
    private ASN1Sequence content;

    private PKIMessages(ASN1Sequence aSN1Sequence0) {
    }

    public PKIMessages(PKIMessage pKIMessage0) {
    }

    public PKIMessages(PKIMessage[] arr_pKIMessage) {
    }

    public static PKIMessages getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    public PKIMessage[] toPKIMessageArray() {
    }
}

