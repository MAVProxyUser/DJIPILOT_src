package org.bouncycastle.asn1.isismtt.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.x500.DirectoryString;

public class Restriction extends ASN1Object {
    private DirectoryString restriction;

    public Restriction(String s) {
    }

    private Restriction(DirectoryString directoryString0) {
        this.restriction = directoryString0;
    }

    public static Restriction getInstance(Object object0) {
    }

    public DirectoryString getRestriction() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

