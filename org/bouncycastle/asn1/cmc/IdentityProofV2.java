package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.util.Arrays;

public class IdentityProofV2 extends ASN1Object {
    private final AlgorithmIdentifier macAlgId;
    private final AlgorithmIdentifier proofAlgID;
    private final byte[] witness;

    private IdentityProofV2(ASN1Sequence aSN1Sequence0) {
    }

    public IdentityProofV2(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) {
        this.proofAlgID = algorithmIdentifier0;
        this.macAlgId = algorithmIdentifier1;
        this.witness = Arrays.clone(arr_b);
    }

    public static IdentityProofV2 getInstance(Object object0) {
        if((object0 instanceof IdentityProofV2)) {
            return (IdentityProofV2)object0;
        }
        return object0 == null ? null : new IdentityProofV2(ASN1Sequence.getInstance(object0));
    }

    public AlgorithmIdentifier getMacAlgId() {
    }

    public AlgorithmIdentifier getProofAlgID() {
    }

    public byte[] getWitness() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

