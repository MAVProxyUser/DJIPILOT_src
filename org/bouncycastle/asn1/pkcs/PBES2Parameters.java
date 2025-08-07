package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class PBES2Parameters extends ASN1Object implements PKCSObjectIdentifiers {
    private KeyDerivationFunc func;
    private EncryptionScheme scheme;

    private PBES2Parameters(ASN1Sequence aSN1Sequence0) {
    }

    public PBES2Parameters(KeyDerivationFunc keyDerivationFunc0, EncryptionScheme encryptionScheme0) {
    }

    public EncryptionScheme getEncryptionScheme() {
        return this.scheme;
    }

    public static PBES2Parameters getInstance(Object object0) {
        if((object0 instanceof PBES2Parameters)) {
            return (PBES2Parameters)object0;
        }
        return object0 == null ? null : new PBES2Parameters(ASN1Sequence.getInstance(object0));
    }

    public KeyDerivationFunc getKeyDerivationFunc() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

