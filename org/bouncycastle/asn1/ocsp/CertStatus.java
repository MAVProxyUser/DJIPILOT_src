package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class CertStatus extends ASN1Object implements ASN1Choice {
    private int tagNo;
    private ASN1Encodable value;

    public CertStatus() {
    }

    public CertStatus(int v, ASN1Encodable aSN1Encodable0) {
        this.tagNo = v;
        this.value = aSN1Encodable0;
    }

    private CertStatus(ASN1TaggedObject aSN1TaggedObject0) {
    }

    public CertStatus(RevokedInfo revokedInfo0) {
    }

    public static CertStatus getInstance(Object object0) {
    }

    public static CertStatus getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return CertStatus.getInstance(aSN1TaggedObject0.getObject());
    }

    public ASN1Encodable getStatus() {
        return this.value;
    }

    public int getTagNo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

