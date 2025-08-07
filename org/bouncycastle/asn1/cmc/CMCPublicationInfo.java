package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.crmf.PKIPublicationInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.util.Arrays;

public class CMCPublicationInfo extends ASN1Object {
    private final ASN1Sequence certHashes;
    private final AlgorithmIdentifier hashAlg;
    private final PKIPublicationInfo pubInfo;

    private CMCPublicationInfo(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 3) {
            this.hashAlg = AlgorithmIdentifier.getInstance(aSN1Sequence0.getObjectAt(0));
            this.certHashes = ASN1Sequence.getInstance(aSN1Sequence0.getObjectAt(1));
            this.pubInfo = PKIPublicationInfo.getInstance(aSN1Sequence0.getObjectAt(2));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public CMCPublicationInfo(AlgorithmIdentifier algorithmIdentifier0, byte[][] arr2_b, PKIPublicationInfo pKIPublicationInfo0) {
        this.hashAlg = algorithmIdentifier0;
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        for(int v = 0; v != arr2_b.length; ++v) {
            aSN1EncodableVector0.add(new DEROctetString(Arrays.clone(arr2_b[v])));
        }
        this.certHashes = new DERSequence(aSN1EncodableVector0);
        this.pubInfo = pKIPublicationInfo0;
    }

    public byte[][] getCertHashes() {
        byte[][] arr2_b = new byte[this.certHashes.size()][];
        for(int v = 0; v != arr2_b.length; ++v) {
            arr2_b[v] = Arrays.clone(ASN1OctetString.getInstance(this.certHashes.getObjectAt(v)).getOctets());
        }
        return arr2_b;
    }

    public AlgorithmIdentifier getHashAlg() {
        return this.hashAlg;
    }

    public static CMCPublicationInfo getInstance(Object object0) {
    }

    public PKIPublicationInfo getPubInfo() {
        return this.pubInfo;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

