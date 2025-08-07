package org.bouncycastle.asn1.dvcs;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.PolicyInformation;

public class PathProcInput extends ASN1Object {
    private PolicyInformation[] acceptablePolicySet;
    private boolean explicitPolicyReqd;
    private boolean inhibitAnyPolicy;
    private boolean inhibitPolicyMapping;

    public PathProcInput(PolicyInformation[] arr_policyInformation) {
    }

    public PathProcInput(PolicyInformation[] arr_policyInformation, boolean z, boolean z1, boolean z2) {
    }

    private static PolicyInformation[] fromSequence(ASN1Sequence aSN1Sequence0) {
    }

    public PolicyInformation[] getAcceptablePolicySet() {
    }

    public static PathProcInput getInstance(Object object0) {
    }

    public static PathProcInput getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public boolean isExplicitPolicyReqd() {
    }

    public boolean isInhibitAnyPolicy() {
    }

    public boolean isInhibitPolicyMapping() {
    }

    private void setExplicitPolicyReqd(boolean z) {
        this.explicitPolicyReqd = z;
    }

    private void setInhibitAnyPolicy(boolean z) {
    }

    private void setInhibitPolicyMapping(boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

