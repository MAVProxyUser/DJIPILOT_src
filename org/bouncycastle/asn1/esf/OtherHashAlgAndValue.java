package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class OtherHashAlgAndValue extends ASN1Object {
    private AlgorithmIdentifier hashAlgorithm;
    private ASN1OctetString hashValue;

    private OtherHashAlgAndValue(ASN1Sequence aSN1Sequence0) {
    }

    public OtherHashAlgAndValue(AlgorithmIdentifier algorithmIdentifier0, ASN1OctetString aSN1OctetString0) {
        this.hashAlgorithm = algorithmIdentifier0;
        this.hashValue = aSN1OctetString0;
    }

    public AlgorithmIdentifier getHashAlgorithm() {
    }

    public ASN1OctetString getHashValue() {
    }

    public static OtherHashAlgAndValue getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

