package org.bouncycastle.asn1.bc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo;
import org.bouncycastle.asn1.x509.Certificate;

public class EncryptedPrivateKeyData extends ASN1Object {
    private final Certificate[] certificateChain;
    private final EncryptedPrivateKeyInfo encryptedPrivateKeyInfo;

    private EncryptedPrivateKeyData(ASN1Sequence aSN1Sequence0) {
    }

    public EncryptedPrivateKeyData(EncryptedPrivateKeyInfo encryptedPrivateKeyInfo0, Certificate[] arr_certificate) {
    }

    public Certificate[] getCertificateChain() {
    }

    public EncryptedPrivateKeyInfo getEncryptedPrivateKeyInfo() {
    }

    public static EncryptedPrivateKeyData getInstance(Object object0) {
        if((object0 instanceof EncryptedPrivateKeyData)) {
            return (EncryptedPrivateKeyData)object0;
        }
        return object0 == null ? null : new EncryptedPrivateKeyData(ASN1Sequence.getInstance(object0));
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

