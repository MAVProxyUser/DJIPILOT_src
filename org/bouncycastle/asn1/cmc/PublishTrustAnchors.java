package org.bouncycastle.asn1.cmc;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.util.Arrays;

public class PublishTrustAnchors extends ASN1Object {
    private final ASN1Sequence anchorHashes;
    private final AlgorithmIdentifier hashAlgorithm;
    private final ASN1Integer seqNumber;

    public PublishTrustAnchors(BigInteger bigInteger0, AlgorithmIdentifier algorithmIdentifier0, byte[][] arr2_b) {
        this.seqNumber = new ASN1Integer(bigInteger0);
        this.hashAlgorithm = algorithmIdentifier0;
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        for(int v = 0; v != arr2_b.length; ++v) {
            aSN1EncodableVector0.add(new DEROctetString(Arrays.clone(arr2_b[v])));
        }
        this.anchorHashes = new DERSequence(aSN1EncodableVector0);
    }

    private PublishTrustAnchors(ASN1Sequence aSN1Sequence0) {
    }

    public byte[][] getAnchorHashes() {
    }

    public AlgorithmIdentifier getHashAlgorithm() {
    }

    public static PublishTrustAnchors getInstance(Object object0) {
    }

    public BigInteger getSeqNumber() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

