package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;

public class ContentIdentifier extends ASN1Object {
    ASN1OctetString value;

    private ContentIdentifier(ASN1OctetString aSN1OctetString0) {
        this.value = aSN1OctetString0;
    }

    public ContentIdentifier(byte[] arr_b) {
    }

    public static ContentIdentifier getInstance(Object object0) {
    }

    public ASN1OctetString getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return this.value;
    }
}

