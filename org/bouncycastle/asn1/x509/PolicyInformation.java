package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class PolicyInformation extends ASN1Object {
    private ASN1ObjectIdentifier policyIdentifier;
    private ASN1Sequence policyQualifiers;

    public PolicyInformation(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public PolicyInformation(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Sequence aSN1Sequence0) {
    }

    private PolicyInformation(ASN1Sequence aSN1Sequence0) {
    }

    public static PolicyInformation getInstance(Object object0) {
        return object0 == null || ((object0 instanceof PolicyInformation)) ? ((PolicyInformation)object0) : new PolicyInformation(ASN1Sequence.getInstance(object0));
    }

    public ASN1ObjectIdentifier getPolicyIdentifier() {
    }

    public ASN1Sequence getPolicyQualifiers() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.policyIdentifier);
        ASN1Sequence aSN1Sequence0 = this.policyQualifiers;
        if(aSN1Sequence0 != null) {
            aSN1EncodableVector0.add(aSN1Sequence0);
        }
        return new DERSequence(aSN1EncodableVector0);
    }

    @Override
    public String toString() {
    }
}

