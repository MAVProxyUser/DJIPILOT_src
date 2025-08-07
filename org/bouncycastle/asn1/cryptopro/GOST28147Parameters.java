package org.bouncycastle.asn1.cryptopro;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class GOST28147Parameters extends ASN1Object {
    private ASN1OctetString iv;
    private ASN1ObjectIdentifier paramSet;

    public GOST28147Parameters(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1ObjectIdentifier getEncryptionParamSet() {
    }

    public byte[] getIV() {
    }

    public static GOST28147Parameters getInstance(Object object0) {
    }

    public static GOST28147Parameters getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

