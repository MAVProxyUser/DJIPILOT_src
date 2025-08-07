package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class SignaturePolicyId extends ASN1Object {
    private OtherHashAlgAndValue sigPolicyHash;
    private ASN1ObjectIdentifier sigPolicyId;
    private SigPolicyQualifiers sigPolicyQualifiers;

    public SignaturePolicyId(ASN1ObjectIdentifier aSN1ObjectIdentifier0, OtherHashAlgAndValue otherHashAlgAndValue0) {
    }

    public SignaturePolicyId(ASN1ObjectIdentifier aSN1ObjectIdentifier0, OtherHashAlgAndValue otherHashAlgAndValue0, SigPolicyQualifiers sigPolicyQualifiers0) {
    }

    private SignaturePolicyId(ASN1Sequence aSN1Sequence0) {
    }

    public static SignaturePolicyId getInstance(Object object0) {
        if((object0 instanceof SignaturePolicyId)) {
            return (SignaturePolicyId)object0;
        }
        return object0 == null ? null : new SignaturePolicyId(ASN1Sequence.getInstance(object0));
    }

    public OtherHashAlgAndValue getSigPolicyHash() {
    }

    public ASN1ObjectIdentifier getSigPolicyId() {
    }

    public SigPolicyQualifiers getSigPolicyQualifiers() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

