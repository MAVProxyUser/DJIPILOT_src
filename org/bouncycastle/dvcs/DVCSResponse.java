package org.bouncycastle.dvcs;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.cms.CMSSignedData;

public class DVCSResponse extends DVCSMessage {
    private org.bouncycastle.asn1.dvcs.DVCSResponse asn1;

    public DVCSResponse(ContentInfo contentInfo0) throws DVCSConstructionException {
    }

    public DVCSResponse(CMSSignedData cMSSignedData0) throws DVCSConstructionException {
    }

    @Override  // org.bouncycastle.dvcs.DVCSMessage
    public ASN1Encodable getContent() {
    }
}

