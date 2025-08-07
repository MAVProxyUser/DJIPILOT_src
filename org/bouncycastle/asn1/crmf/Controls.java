package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class Controls extends ASN1Object {
    private ASN1Sequence content;

    private Controls(ASN1Sequence aSN1Sequence0) {
    }

    public Controls(AttributeTypeAndValue attributeTypeAndValue0) {
    }

    public Controls(AttributeTypeAndValue[] arr_attributeTypeAndValue) {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        for(int v = 0; v < arr_attributeTypeAndValue.length; ++v) {
            aSN1EncodableVector0.add(arr_attributeTypeAndValue[v]);
        }
        this.content = new DERSequence(aSN1EncodableVector0);
    }

    public static Controls getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    public AttributeTypeAndValue[] toAttributeTypeAndValueArray() {
    }
}

