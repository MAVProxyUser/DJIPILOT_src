package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class RecipientIdentifier extends ASN1Object implements ASN1Choice {
    private ASN1Encodable id;

    public RecipientIdentifier(ASN1OctetString aSN1OctetString0) {
    }

    public RecipientIdentifier(ASN1Primitive aSN1Primitive0) {
    }

    public RecipientIdentifier(IssuerAndSerialNumber issuerAndSerialNumber0) {
        this.id = issuerAndSerialNumber0;
    }

    public ASN1Encodable getId() {
    }

    public static RecipientIdentifier getInstance(Object object0) {
    }

    public boolean isTagged() {
        return this.id instanceof ASN1TaggedObject;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

