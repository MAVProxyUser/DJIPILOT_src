package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.GeneralName;

public class EncKeyWithID extends ASN1Object {
    private final ASN1Encodable identifier;
    private final PrivateKeyInfo privKeyInfo;

    private EncKeyWithID(ASN1Sequence aSN1Sequence0) {
    }

    public EncKeyWithID(PrivateKeyInfo privateKeyInfo0) {
    }

    public EncKeyWithID(PrivateKeyInfo privateKeyInfo0, DERUTF8String dERUTF8String0) {
    }

    public EncKeyWithID(PrivateKeyInfo privateKeyInfo0, GeneralName generalName0) {
    }

    public ASN1Encodable getIdentifier() {
    }

    public static EncKeyWithID getInstance(Object object0) {
    }

    public PrivateKeyInfo getPrivateKey() {
        return this.privKeyInfo;
    }

    public boolean hasIdentifier() {
    }

    public boolean isIdentifierUTF8String() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

