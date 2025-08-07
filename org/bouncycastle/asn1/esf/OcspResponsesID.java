package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class OcspResponsesID extends ASN1Object {
    private OcspIdentifier ocspIdentifier;
    private OtherHash ocspRepHash;

    private OcspResponsesID(ASN1Sequence aSN1Sequence0) {
    }

    public OcspResponsesID(OcspIdentifier ocspIdentifier0) {
    }

    public OcspResponsesID(OcspIdentifier ocspIdentifier0, OtherHash otherHash0) {
    }

    public static OcspResponsesID getInstance(Object object0) {
    }

    public OcspIdentifier getOcspIdentifier() {
    }

    public OtherHash getOcspRepHash() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

