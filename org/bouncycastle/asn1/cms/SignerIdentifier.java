package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;

public class SignerIdentifier extends ASN1Object implements ASN1Choice {
    private ASN1Encodable id;

    public SignerIdentifier(ASN1OctetString aSN1OctetString0) {
    }

    public SignerIdentifier(ASN1Primitive aSN1Primitive0) {
    }

    public SignerIdentifier(IssuerAndSerialNumber issuerAndSerialNumber0) {
    }

    public ASN1Encodable getId() {
    }

    public static SignerIdentifier getInstance(Object object0) {
    }

    public boolean isTagged() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

