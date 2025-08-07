package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERUTF8String;

public class PKIFreeText extends ASN1Object {
    ASN1Sequence strings;

    public PKIFreeText(String s) {
    }

    private PKIFreeText(ASN1Sequence aSN1Sequence0) {
    }

    public PKIFreeText(DERUTF8String dERUTF8String0) {
    }

    public PKIFreeText(String[] arr_s) {
    }

    public PKIFreeText(DERUTF8String[] arr_dERUTF8String) {
    }

    public static PKIFreeText getInstance(Object object0) {
        if((object0 instanceof PKIFreeText)) {
            return (PKIFreeText)object0;
        }
        return object0 == null ? null : new PKIFreeText(ASN1Sequence.getInstance(object0));
    }

    public static PKIFreeText getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public DERUTF8String getStringAt(int v) {
    }

    public int size() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return this.strings;
    }
}

