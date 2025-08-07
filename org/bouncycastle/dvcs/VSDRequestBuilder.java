package org.bouncycastle.dvcs;

import java.util.Date;
import org.bouncycastle.asn1.dvcs.DVCSTime;
import org.bouncycastle.cms.CMSSignedData;

public class VSDRequestBuilder extends DVCSRequestBuilder {
    public DVCSRequest build(CMSSignedData cMSSignedData0) throws DVCSException {
    }

    public void setRequestTime(Date date0) {
        this.requestInformationBuilder.setRequestTime(new DVCSTime(date0));
    }
}

