package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class Signature extends ASN1Object {
    ASN1Sequence certs;
    DERBitString signature;
    AlgorithmIdentifier signatureAlgorithm;

    private Signature(ASN1Sequence aSN1Sequence0) {
    }

    public Signature(AlgorithmIdentifier algorithmIdentifier0, DERBitString dERBitString0) {
    }

    public Signature(AlgorithmIdentifier algorithmIdentifier0, DERBitString dERBitString0, ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Sequence getCerts() {
    }

    public static Signature getInstance(Object object0) {
    }

    public static Signature getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return Signature.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public DERBitString getSignature() {
        return this.signature;
    }

    public AlgorithmIdentifier getSignatureAlgorithm() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

