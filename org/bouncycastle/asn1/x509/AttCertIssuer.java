package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class AttCertIssuer extends ASN1Object implements ASN1Choice {
    ASN1Primitive choiceObj;
    ASN1Encodable obj;

    public AttCertIssuer(GeneralNames generalNames0) {
    }

    public AttCertIssuer(V2Form v2Form0) {
    }

    public static AttCertIssuer getInstance(Object object0) {
    }

    public static AttCertIssuer getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1Encodable getIssuer() {
        return this.obj;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

