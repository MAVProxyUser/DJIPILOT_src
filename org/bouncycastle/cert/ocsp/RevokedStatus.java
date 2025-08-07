package org.bouncycastle.cert.ocsp;

import java.util.Date;
import org.bouncycastle.asn1.ocsp.RevokedInfo;

public class RevokedStatus implements CertificateStatus {
    RevokedInfo info;

    public RevokedStatus(Date date0, int v) {
    }

    public RevokedStatus(RevokedInfo revokedInfo0) {
    }

    public int getRevocationReason() {
    }

    public Date getRevocationTime() {
    }

    public boolean hasRevocationReason() {
    }
}

