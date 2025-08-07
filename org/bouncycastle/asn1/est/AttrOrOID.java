package org.bouncycastle.asn1.est;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.pkcs.Attribute;

public class AttrOrOID extends ASN1Object implements ASN1Choice {
    private final Attribute attribute;
    private final ASN1ObjectIdentifier oid;

    public AttrOrOID(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public AttrOrOID(Attribute attribute0) {
    }

    public Attribute getAttribute() {
    }

    public static AttrOrOID getInstance(Object object0) {
    }

    public ASN1ObjectIdentifier getOid() {
    }

    public boolean isOid() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

