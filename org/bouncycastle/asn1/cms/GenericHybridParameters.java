package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class GenericHybridParameters extends ASN1Object {
    private final AlgorithmIdentifier dem;
    private final AlgorithmIdentifier kem;

    private GenericHybridParameters(ASN1Sequence aSN1Sequence0) {
    }

    public GenericHybridParameters(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1) {
    }

    public AlgorithmIdentifier getDem() {
    }

    public static GenericHybridParameters getInstance(Object object0) {
        if((object0 instanceof GenericHybridParameters)) {
            return (GenericHybridParameters)object0;
        }
        return object0 == null ? null : new GenericHybridParameters(ASN1Sequence.getInstance(object0));
    }

    public AlgorithmIdentifier getKem() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

