package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.SubjectKeyIdentifier;

public class OriginatorIdentifierOrKey extends ASN1Object implements ASN1Choice {
    private ASN1Encodable id;

    public OriginatorIdentifierOrKey(ASN1OctetString aSN1OctetString0) {
        this(new SubjectKeyIdentifier(aSN1OctetString0.getOctets()));
    }

    public OriginatorIdentifierOrKey(ASN1Primitive aSN1Primitive0) {
    }

    public OriginatorIdentifierOrKey(IssuerAndSerialNumber issuerAndSerialNumber0) {
        this.id = issuerAndSerialNumber0;
    }

    public OriginatorIdentifierOrKey(OriginatorPublicKey originatorPublicKey0) {
    }

    public OriginatorIdentifierOrKey(SubjectKeyIdentifier subjectKeyIdentifier0) {
    }

    public ASN1Encodable getId() {
    }

    public static OriginatorIdentifierOrKey getInstance(Object object0) {
    }

    public static OriginatorIdentifierOrKey getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public IssuerAndSerialNumber getIssuerAndSerialNumber() {
    }

    public OriginatorPublicKey getOriginatorKey() {
    }

    public SubjectKeyIdentifier getSubjectKeyIdentifier() {
        return !(this.id instanceof ASN1TaggedObject) || ((ASN1TaggedObject)this.id).getTagNo() != 0 ? null : SubjectKeyIdentifier.getInstance(((ASN1TaggedObject)this.id), false);
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

