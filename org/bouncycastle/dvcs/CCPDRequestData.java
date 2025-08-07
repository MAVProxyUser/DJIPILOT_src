package org.bouncycastle.dvcs;

import org.bouncycastle.asn1.dvcs.Data;

public class CCPDRequestData extends DVCSRequestData {
    CCPDRequestData(Data data0) throws DVCSConstructionException {
        super(data0);
        this.initDigest();
    }

    public MessageImprint getMessageImprint() {
    }

    private void initDigest() throws DVCSConstructionException {
    }
}

