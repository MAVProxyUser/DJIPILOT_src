package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.cmp.PBMParameter;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class PKMACValue extends ASN1Object {
    private AlgorithmIdentifier algId;
    private DERBitString value;

    private PKMACValue(ASN1Sequence aSN1Sequence0) {
    }

    public PKMACValue(PBMParameter pBMParameter0, DERBitString dERBitString0) {
    }

    public PKMACValue(AlgorithmIdentifier algorithmIdentifier0, DERBitString dERBitString0) {
    }

    public AlgorithmIdentifier getAlgId() {
    }

    public static PKMACValue getInstance(Object object0) {
    }

    public static PKMACValue getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public DERBitString getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

