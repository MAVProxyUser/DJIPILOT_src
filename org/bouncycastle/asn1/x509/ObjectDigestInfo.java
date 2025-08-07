package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Enumerated;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;

public class ObjectDigestInfo extends ASN1Object {
    AlgorithmIdentifier digestAlgorithm;
    ASN1Enumerated digestedObjectType;
    DERBitString objectDigest;
    public static final int otherObjectDigest;
    ASN1ObjectIdentifier otherObjectTypeID;
    public static final int publicKey;
    public static final int publicKeyCert;

    public ObjectDigestInfo(int v, ASN1ObjectIdentifier aSN1ObjectIdentifier0, AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
    }

    private ObjectDigestInfo(ASN1Sequence aSN1Sequence0) {
    }

    public AlgorithmIdentifier getDigestAlgorithm() {
    }

    public ASN1Enumerated getDigestedObjectType() {
        return this.digestedObjectType;
    }

    public static ObjectDigestInfo getInstance(Object object0) {
    }

    public static ObjectDigestInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public DERBitString getObjectDigest() {
    }

    public ASN1ObjectIdentifier getOtherObjectTypeID() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

