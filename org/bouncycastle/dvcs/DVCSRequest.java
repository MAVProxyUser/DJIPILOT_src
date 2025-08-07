package org.bouncycastle.dvcs;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.cms.CMSSignedData;

public class DVCSRequest extends DVCSMessage {
    private org.bouncycastle.asn1.dvcs.DVCSRequest asn1;
    private DVCSRequestData data;
    private DVCSRequestInfo reqInfo;

    public DVCSRequest(ContentInfo contentInfo0) throws DVCSConstructionException {
    }

    public DVCSRequest(CMSSignedData cMSSignedData0) throws DVCSConstructionException {
    }

    @Override  // org.bouncycastle.dvcs.DVCSMessage
    public ASN1Encodable getContent() {
    }

    public DVCSRequestData getData() {
        return this.data;
    }

    public DVCSRequestInfo getRequestInfo() {
    }

    public GeneralName getTransactionIdentifier() {
    }
}

