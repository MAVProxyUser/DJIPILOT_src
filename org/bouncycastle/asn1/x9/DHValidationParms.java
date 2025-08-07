package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;

public class DHValidationParms extends ASN1Object {
    private ASN1Integer pgenCounter;
    private DERBitString seed;

    private DHValidationParms(ASN1Sequence aSN1Sequence0) {
    }

    public DHValidationParms(DERBitString dERBitString0, ASN1Integer aSN1Integer0) {
    }

    public static DHValidationParms getInstance(Object object0) {
    }

    public static DHValidationParms getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1Integer getPgenCounter() {
    }

    public DERBitString getSeed() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

