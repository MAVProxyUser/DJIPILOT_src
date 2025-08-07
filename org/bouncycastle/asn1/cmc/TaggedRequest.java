package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.crmf.CertReqMsg;

public class TaggedRequest extends ASN1Object implements ASN1Choice {
    public static final int CRM;
    public static final int ORM;
    public static final int TCR;
    private final int tagNo;
    private final ASN1Encodable value;

    private TaggedRequest(ASN1Sequence aSN1Sequence0) {
        this.tagNo = 2;
        this.value = aSN1Sequence0;
    }

    public TaggedRequest(TaggedCertificationRequest taggedCertificationRequest0) {
    }

    public TaggedRequest(CertReqMsg certReqMsg0) {
    }

    public static TaggedRequest getInstance(Object object0) {
    }

    public int getTagNo() {
        return this.tagNo;
    }

    public ASN1Encodable getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

