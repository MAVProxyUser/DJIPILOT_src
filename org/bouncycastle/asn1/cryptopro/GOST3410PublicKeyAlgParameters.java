package org.bouncycastle.asn1.cryptopro;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class GOST3410PublicKeyAlgParameters extends ASN1Object {
    private ASN1ObjectIdentifier digestParamSet;
    private ASN1ObjectIdentifier encryptionParamSet;
    private ASN1ObjectIdentifier publicKeyParamSet;

    public GOST3410PublicKeyAlgParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1ObjectIdentifier aSN1ObjectIdentifier1) {
    }

    public GOST3410PublicKeyAlgParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1ObjectIdentifier aSN1ObjectIdentifier1, ASN1ObjectIdentifier aSN1ObjectIdentifier2) {
    }

    public GOST3410PublicKeyAlgParameters(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1ObjectIdentifier getDigestParamSet() {
    }

    public ASN1ObjectIdentifier getEncryptionParamSet() {
    }

    public static GOST3410PublicKeyAlgParameters getInstance(Object object0) {
    }

    public static GOST3410PublicKeyAlgParameters getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1ObjectIdentifier getPublicKeyParamSet() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

