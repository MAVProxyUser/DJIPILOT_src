package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class AlgorithmIdentifier extends ASN1Object {
    private ASN1ObjectIdentifier algorithm;
    private ASN1Encodable parameters;

    public AlgorithmIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public AlgorithmIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    private AlgorithmIdentifier(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() >= 1 && aSN1Sequence0.size() <= 2) {
            this.algorithm = ASN1ObjectIdentifier.getInstance(aSN1Sequence0.getObjectAt(0));
            this.parameters = aSN1Sequence0.size() == 2 ? aSN1Sequence0.getObjectAt(1) : null;
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
    }

    public ASN1ObjectIdentifier getAlgorithm() {
    }

    public static AlgorithmIdentifier getInstance(Object object0) {
    }

    public static AlgorithmIdentifier getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1Encodable getParameters() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

