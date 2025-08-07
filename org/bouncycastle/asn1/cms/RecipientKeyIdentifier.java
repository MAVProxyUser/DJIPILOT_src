package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class RecipientKeyIdentifier extends ASN1Object {
    private ASN1GeneralizedTime date;
    private OtherKeyAttribute other;
    private ASN1OctetString subjectKeyIdentifier;

    public RecipientKeyIdentifier(ASN1OctetString aSN1OctetString0, ASN1GeneralizedTime aSN1GeneralizedTime0, OtherKeyAttribute otherKeyAttribute0) {
    }

    public RecipientKeyIdentifier(ASN1Sequence aSN1Sequence0) {
    }

    public RecipientKeyIdentifier(byte[] arr_b) {
    }

    public RecipientKeyIdentifier(byte[] arr_b, ASN1GeneralizedTime aSN1GeneralizedTime0, OtherKeyAttribute otherKeyAttribute0) {
    }

    public ASN1GeneralizedTime getDate() {
        return this.date;
    }

    public static RecipientKeyIdentifier getInstance(Object object0) {
    }

    public static RecipientKeyIdentifier getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public OtherKeyAttribute getOtherKeyAttribute() {
    }

    public ASN1OctetString getSubjectKeyIdentifier() {
        return this.subjectKeyIdentifier;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

