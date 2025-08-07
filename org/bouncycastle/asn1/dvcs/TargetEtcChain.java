package org.bouncycastle.asn1.dvcs;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class TargetEtcChain extends ASN1Object {
    private ASN1Sequence chain;
    private PathProcInput pathProcInput;
    private CertEtcToken target;

    private TargetEtcChain(ASN1Sequence aSN1Sequence0) {
    }

    public TargetEtcChain(CertEtcToken certEtcToken0) {
    }

    public TargetEtcChain(CertEtcToken certEtcToken0, PathProcInput pathProcInput0) {
    }

    public TargetEtcChain(CertEtcToken certEtcToken0, CertEtcToken[] arr_certEtcToken) {
        this(certEtcToken0, arr_certEtcToken, null);
    }

    public TargetEtcChain(CertEtcToken certEtcToken0, CertEtcToken[] arr_certEtcToken, PathProcInput pathProcInput0) {
        this.target = certEtcToken0;
        if(arr_certEtcToken != null) {
            this.chain = new DERSequence(arr_certEtcToken);
        }
        this.pathProcInput = pathProcInput0;
    }

    public static TargetEtcChain[] arrayFromSequence(ASN1Sequence aSN1Sequence0) {
    }

    private void extractPathProcInput(ASN1Encodable aSN1Encodable0) {
        ASN1TaggedObject aSN1TaggedObject0 = ASN1TaggedObject.getInstance(aSN1Encodable0);
        if(aSN1TaggedObject0.getTagNo() == 0) {
            this.pathProcInput = PathProcInput.getInstance(aSN1TaggedObject0, false);
            return;
        }
        throw new IllegalArgumentException("Unknown tag encountered: " + aSN1TaggedObject0.getTagNo());
    }

    public CertEtcToken[] getChain() {
    }

    public static TargetEtcChain getInstance(Object object0) {
    }

    public static TargetEtcChain getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public PathProcInput getPathProcInput() {
    }

    public CertEtcToken getTarget() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

