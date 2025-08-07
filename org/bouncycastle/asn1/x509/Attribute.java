package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.DERSequence;

public class Attribute extends ASN1Object {
    private ASN1ObjectIdentifier attrType;
    private ASN1Set attrValues;

    public Attribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Set aSN1Set0) {
    }

    private Attribute(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1ObjectIdentifier getAttrType() {
    }

    public ASN1Set getAttrValues() {
    }

    public ASN1Encodable[] getAttributeValues() {
    }

    public static Attribute getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.attrType);
        aSN1EncodableVector0.add(this.attrValues);
        return new DERSequence(aSN1EncodableVector0);
    }
}

