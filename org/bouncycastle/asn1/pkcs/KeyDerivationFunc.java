package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class KeyDerivationFunc extends ASN1Object {
    private AlgorithmIdentifier algId;

    public KeyDerivationFunc(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
        this.algId = new AlgorithmIdentifier(aSN1ObjectIdentifier0, aSN1Encodable0);
    }

    private KeyDerivationFunc(ASN1Sequence aSN1Sequence0) {
        this.algId = AlgorithmIdentifier.getInstance(aSN1Sequence0);
    }

    public ASN1ObjectIdentifier getAlgorithm() {
    }

    public static KeyDerivationFunc getInstance(Object object0) {
    }

    public ASN1Encodable getParameters() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

