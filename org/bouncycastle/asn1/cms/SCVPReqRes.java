package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class SCVPReqRes extends ASN1Object {
    private final ContentInfo request;
    private final ContentInfo response;

    private SCVPReqRes(ASN1Sequence aSN1Sequence0) {
    }

    public SCVPReqRes(ContentInfo contentInfo0) {
    }

    public SCVPReqRes(ContentInfo contentInfo0, ContentInfo contentInfo1) {
    }

    public static SCVPReqRes getInstance(Object object0) {
    }

    public ContentInfo getRequest() {
    }

    public ContentInfo getResponse() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

