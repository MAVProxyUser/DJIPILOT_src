package org.bouncycastle.dvcs;

import org.bouncycastle.cms.CMSSignedData;
import org.bouncycastle.cms.CMSSignedDataGenerator;

public class SignedDVCSMessageGenerator {
    private final CMSSignedDataGenerator signedDataGen;

    public SignedDVCSMessageGenerator(CMSSignedDataGenerator cMSSignedDataGenerator0) {
        this.signedDataGen = cMSSignedDataGenerator0;
    }

    public CMSSignedData build(DVCSMessage dVCSMessage0) throws DVCSException {
    }
}

