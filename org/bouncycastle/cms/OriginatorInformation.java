package org.bouncycastle.cms;

import org.bouncycastle.asn1.cms.OriginatorInfo;
import org.bouncycastle.util.Store;

public class OriginatorInformation {
    private OriginatorInfo originatorInfo;

    OriginatorInformation(OriginatorInfo originatorInfo0) {
        this.originatorInfo = originatorInfo0;
    }

    public Store getCRLs() {
    }

    public Store getCertificates() {
    }

    public OriginatorInfo toASN1Structure() {
    }
}

