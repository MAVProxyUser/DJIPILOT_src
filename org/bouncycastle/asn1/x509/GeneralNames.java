package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class GeneralNames extends ASN1Object {
    private final GeneralName[] names;

    private GeneralNames(ASN1Sequence aSN1Sequence0) {
    }

    public GeneralNames(GeneralName generalName0) {
        this.names = new GeneralName[]{generalName0};
    }

    public GeneralNames(GeneralName[] arr_generalName) {
        this.names = arr_generalName;
    }

    public static GeneralNames fromExtensions(Extensions extensions0, ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static GeneralNames getInstance(Object object0) {
    }

    public static GeneralNames getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public GeneralName[] getNames() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

