package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class DigestInfo extends ASN1Object {
    private AlgorithmIdentifier algId;
    private byte[] digest;

    public DigestInfo(ASN1Sequence aSN1Sequence0) {
    }

    public DigestInfo(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
        this.digest = arr_b;
        this.algId = algorithmIdentifier0;
    }

    public AlgorithmIdentifier getAlgorithmId() {
    }

    public byte[] getDigest() {
    }

    public static DigestInfo getInstance(Object object0) {
    }

    public static DigestInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return DigestInfo.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

