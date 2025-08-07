package org.bouncycastle.asn1.bc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class EncryptedSecretKeyData extends ASN1Object {
    private final ASN1OctetString encryptedKeyData;
    private final AlgorithmIdentifier keyEncryptionAlgorithm;

    private EncryptedSecretKeyData(ASN1Sequence aSN1Sequence0) {
    }

    public EncryptedSecretKeyData(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
    }

    public byte[] getEncryptedKeyData() {
    }

    public static EncryptedSecretKeyData getInstance(Object object0) {
        if((object0 instanceof EncryptedSecretKeyData)) {
            return (EncryptedSecretKeyData)object0;
        }
        return object0 == null ? null : new EncryptedSecretKeyData(ASN1Sequence.getInstance(object0));
    }

    public AlgorithmIdentifier getKeyEncryptionAlgorithm() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

