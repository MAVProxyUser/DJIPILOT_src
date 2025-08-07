package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class GenMsgContent extends ASN1Object {
    private ASN1Sequence content;

    private GenMsgContent(ASN1Sequence aSN1Sequence0) {
    }

    public GenMsgContent(InfoTypeAndValue infoTypeAndValue0) {
    }

    public GenMsgContent(InfoTypeAndValue[] arr_infoTypeAndValue) {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        for(int v = 0; v < arr_infoTypeAndValue.length; ++v) {
            aSN1EncodableVector0.add(arr_infoTypeAndValue[v]);
        }
        this.content = new DERSequence(aSN1EncodableVector0);
    }

    public static GenMsgContent getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return this.content;
    }

    public InfoTypeAndValue[] toInfoTypeAndValueArray() {
    }
}

