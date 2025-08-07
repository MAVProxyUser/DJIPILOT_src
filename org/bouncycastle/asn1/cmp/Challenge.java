package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class Challenge extends ASN1Object {
    private ASN1OctetString challenge;
    private AlgorithmIdentifier owf;
    private ASN1OctetString witness;

    private Challenge(ASN1Sequence aSN1Sequence0) {
    }

    public Challenge(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b, byte[] arr_b1) {
    }

    public Challenge(byte[] arr_b, byte[] arr_b1) {
    }

    private void addOptional(ASN1EncodableVector aSN1EncodableVector0, ASN1Encodable aSN1Encodable0) {
    }

    public byte[] getChallenge() {
    }

    public static Challenge getInstance(Object object0) {
    }

    public AlgorithmIdentifier getOwf() {
    }

    public byte[] getWitness() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

