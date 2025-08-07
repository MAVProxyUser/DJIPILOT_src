package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class SigPolicyQualifiers extends ASN1Object {
    ASN1Sequence qualifiers;

    private SigPolicyQualifiers(ASN1Sequence aSN1Sequence0) {
    }

    public SigPolicyQualifiers(SigPolicyQualifierInfo[] arr_sigPolicyQualifierInfo) {
    }

    public SigPolicyQualifierInfo getInfoAt(int v) {
    }

    public static SigPolicyQualifiers getInstance(Object object0) {
    }

    public int size() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

