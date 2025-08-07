package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.util.Arrays;

public class SubjectKeyIdentifier extends ASN1Object {
    private byte[] keyidentifier;

    protected SubjectKeyIdentifier(ASN1OctetString aSN1OctetString0) {
        this(aSN1OctetString0.getOctets());
    }

    public SubjectKeyIdentifier(byte[] arr_b) {
        this.keyidentifier = Arrays.clone(arr_b);
    }

    public static SubjectKeyIdentifier fromExtensions(Extensions extensions0) {
    }

    public static SubjectKeyIdentifier getInstance(Object object0) {
    }

    public static SubjectKeyIdentifier getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public byte[] getKeyIdentifier() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

