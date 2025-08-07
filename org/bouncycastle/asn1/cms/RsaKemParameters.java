package org.bouncycastle.asn1.cms;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class RsaKemParameters extends ASN1Object {
    private final AlgorithmIdentifier keyDerivationFunction;
    private final BigInteger keyLength;

    private RsaKemParameters(ASN1Sequence aSN1Sequence0) {
    }

    public RsaKemParameters(AlgorithmIdentifier algorithmIdentifier0, int v) {
    }

    public static RsaKemParameters getInstance(Object object0) {
        if((object0 instanceof RsaKemParameters)) {
            return (RsaKemParameters)object0;
        }
        return object0 == null ? null : new RsaKemParameters(ASN1Sequence.getInstance(object0));
    }

    public AlgorithmIdentifier getKeyDerivationFunction() {
    }

    public BigInteger getKeyLength() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

