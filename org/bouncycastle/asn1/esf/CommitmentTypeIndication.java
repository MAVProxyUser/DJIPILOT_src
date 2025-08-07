package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class CommitmentTypeIndication extends ASN1Object {
    private ASN1ObjectIdentifier commitmentTypeId;
    private ASN1Sequence commitmentTypeQualifier;

    public CommitmentTypeIndication(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public CommitmentTypeIndication(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Sequence aSN1Sequence0) {
    }

    private CommitmentTypeIndication(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1ObjectIdentifier getCommitmentTypeId() {
    }

    public ASN1Sequence getCommitmentTypeQualifier() {
    }

    public static CommitmentTypeIndication getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.commitmentTypeId);
        ASN1Sequence aSN1Sequence0 = this.commitmentTypeQualifier;
        if(aSN1Sequence0 != null) {
            aSN1EncodableVector0.add(aSN1Sequence0);
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

