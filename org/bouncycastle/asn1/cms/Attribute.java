package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;

public class Attribute extends ASN1Object {
    private ASN1ObjectIdentifier attrType;
    private ASN1Set attrValues;

    public Attribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Set aSN1Set0) {
        this.attrType = aSN1ObjectIdentifier0;
        this.attrValues = aSN1Set0;
    }

    private Attribute(ASN1Sequence aSN1Sequence0) {
        this.attrType = (ASN1ObjectIdentifier)aSN1Sequence0.getObjectAt(0);
        this.attrValues = (ASN1Set)aSN1Sequence0.getObjectAt(1);
    }

    public ASN1ObjectIdentifier getAttrType() {
    }

    public ASN1Set getAttrValues() {
    }

    public ASN1Encodable[] getAttributeValues() {
        return this.attrValues.toArray();
    }

    public static Attribute getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

