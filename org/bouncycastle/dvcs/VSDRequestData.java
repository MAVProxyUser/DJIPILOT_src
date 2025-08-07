package org.bouncycastle.dvcs;

import org.bouncycastle.asn1.dvcs.Data;
import org.bouncycastle.cms.CMSSignedData;

public class VSDRequestData extends DVCSRequestData {
    private CMSSignedData doc;

    VSDRequestData(Data data0) throws DVCSConstructionException {
    }

    public byte[] getMessage() {
    }

    public CMSSignedData getParsedMessage() {
    }

    private void initDocument() throws DVCSConstructionException {
    }
}

