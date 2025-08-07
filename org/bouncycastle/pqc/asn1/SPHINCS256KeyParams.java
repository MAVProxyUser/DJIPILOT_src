package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class SPHINCS256KeyParams extends ASN1Object {
    private final AlgorithmIdentifier treeDigest;
    private final ASN1Integer version;

    private SPHINCS256KeyParams(ASN1Sequence aSN1Sequence0) {
    }

    public SPHINCS256KeyParams(AlgorithmIdentifier algorithmIdentifier0) {
    }

    public static final SPHINCS256KeyParams getInstance(Object object0) {
    }

    public AlgorithmIdentifier getTreeDigest() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

