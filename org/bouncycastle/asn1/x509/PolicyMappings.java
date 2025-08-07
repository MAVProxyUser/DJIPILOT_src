package org.bouncycastle.asn1.x509;

import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class PolicyMappings extends ASN1Object {
    ASN1Sequence seq;

    public PolicyMappings(Hashtable hashtable0) {
    }

    private PolicyMappings(ASN1Sequence aSN1Sequence0) {
    }

    public PolicyMappings(CertPolicyId certPolicyId0, CertPolicyId certPolicyId1) {
    }

    public PolicyMappings(CertPolicyId[] arr_certPolicyId, CertPolicyId[] arr_certPolicyId1) {
    }

    public static PolicyMappings getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

