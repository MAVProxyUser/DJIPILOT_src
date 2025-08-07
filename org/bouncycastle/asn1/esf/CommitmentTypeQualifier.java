package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class CommitmentTypeQualifier extends ASN1Object {
    private ASN1ObjectIdentifier commitmentTypeIdentifier;
    private ASN1Encodable qualifier;

    public CommitmentTypeQualifier(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        this(aSN1ObjectIdentifier0, null);
    }

    public CommitmentTypeQualifier(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    private CommitmentTypeQualifier(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1ObjectIdentifier getCommitmentTypeIdentifier() {
    }

    public static CommitmentTypeQualifier getInstance(Object object0) {
        if((object0 instanceof CommitmentTypeQualifier)) {
            return (CommitmentTypeQualifier)object0;
        }
        return object0 == null ? null : new CommitmentTypeQualifier(ASN1Sequence.getInstance(object0));
    }

    public ASN1Encodable getQualifier() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

