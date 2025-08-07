package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class GenRepContent extends ASN1Object {
    private ASN1Sequence content;

    private GenRepContent(ASN1Sequence aSN1Sequence0) {
        this.content = aSN1Sequence0;
    }

    public GenRepContent(InfoTypeAndValue infoTypeAndValue0) {
    }

    public GenRepContent(InfoTypeAndValue[] arr_infoTypeAndValue) {
    }

    public static GenRepContent getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return this.content;
    }

    public InfoTypeAndValue[] toInfoTypeAndValueArray() {
    }
}

