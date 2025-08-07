package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class OriginatorPublicKey extends ASN1Object {
    private AlgorithmIdentifier algorithm;
    private DERBitString publicKey;

    public OriginatorPublicKey(ASN1Sequence aSN1Sequence0) {
        this.algorithm = AlgorithmIdentifier.getInstance(aSN1Sequence0.getObjectAt(0));
        this.publicKey = (DERBitString)aSN1Sequence0.getObjectAt(1);
    }

    public OriginatorPublicKey(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
    }

    public AlgorithmIdentifier getAlgorithm() {
    }

    public static OriginatorPublicKey getInstance(Object object0) {
    }

    public static OriginatorPublicKey getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public DERBitString getPublicKey() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

