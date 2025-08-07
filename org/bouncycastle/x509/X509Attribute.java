package org.bouncycastle.x509;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.x509.Attribute;

public class X509Attribute extends ASN1Object {
    Attribute attr;

    public X509Attribute(String s, ASN1Encodable aSN1Encodable0) {
    }

    public X509Attribute(String s, ASN1EncodableVector aSN1EncodableVector0) {
    }

    X509Attribute(ASN1Encodable aSN1Encodable0) {
    }

    public String getOID() {
    }

    public ASN1Encodable[] getValues() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

