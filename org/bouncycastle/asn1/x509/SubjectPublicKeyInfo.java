package org.bouncycastle.asn1.x509;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;

public class SubjectPublicKeyInfo extends ASN1Object {
    private AlgorithmIdentifier algId;
    private DERBitString keyData;

    public SubjectPublicKeyInfo(ASN1Sequence aSN1Sequence0) {
    }

    public SubjectPublicKeyInfo(AlgorithmIdentifier algorithmIdentifier0, ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public SubjectPublicKeyInfo(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
        this.keyData = new DERBitString(arr_b);
        this.algId = algorithmIdentifier0;
    }

    public AlgorithmIdentifier getAlgorithm() {
    }

    public AlgorithmIdentifier getAlgorithmId() {
    }

    public static SubjectPublicKeyInfo getInstance(Object object0) {
    }

    public static SubjectPublicKeyInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return SubjectPublicKeyInfo.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public ASN1Primitive getPublicKey() throws IOException {
    }

    public DERBitString getPublicKeyData() {
    }

    public ASN1Primitive parsePublicKey() throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

