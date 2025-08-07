package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class AttributeTypeAndValue extends ASN1Object {
    private ASN1ObjectIdentifier type;
    private ASN1Encodable value;

    public AttributeTypeAndValue(String s, ASN1Encodable aSN1Encodable0) {
    }

    public AttributeTypeAndValue(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
        this.type = aSN1ObjectIdentifier0;
        this.value = aSN1Encodable0;
    }

    private AttributeTypeAndValue(ASN1Sequence aSN1Sequence0) {
    }

    public static AttributeTypeAndValue getInstance(Object object0) {
    }

    public ASN1ObjectIdentifier getType() {
    }

    public ASN1Encodable getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

