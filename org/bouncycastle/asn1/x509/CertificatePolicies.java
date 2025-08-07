package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class CertificatePolicies extends ASN1Object {
    private final PolicyInformation[] policyInformation;

    private CertificatePolicies(ASN1Sequence aSN1Sequence0) {
    }

    public CertificatePolicies(PolicyInformation policyInformation0) {
    }

    public CertificatePolicies(PolicyInformation[] arr_policyInformation) {
    }

    public static CertificatePolicies fromExtensions(Extensions extensions0) {
    }

    public static CertificatePolicies getInstance(Object object0) {
    }

    public static CertificatePolicies getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return CertificatePolicies.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public PolicyInformation getPolicyInformation(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public PolicyInformation[] getPolicyInformation() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

