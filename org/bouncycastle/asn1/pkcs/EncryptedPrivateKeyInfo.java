package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class EncryptedPrivateKeyInfo extends ASN1Object {
    private AlgorithmIdentifier algId;
    private ASN1OctetString data;

    private EncryptedPrivateKeyInfo(ASN1Sequence aSN1Sequence0) {
    }

    public EncryptedPrivateKeyInfo(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
    }

    public byte[] getEncryptedData() {
    }

    public AlgorithmIdentifier getEncryptionAlgorithm() {
        return this.algId;
    }

    public static EncryptedPrivateKeyInfo getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.algId);
        aSN1EncodableVector0.add(this.data);
        return new DERSequence(aSN1EncodableVector0);
    }
}

