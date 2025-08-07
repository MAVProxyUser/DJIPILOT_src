package org.bouncycastle.x509;

import java.util.Date;

class CertStatus {
    public static final int UNDETERMINED;
    public static final int UNREVOKED;
    int certStatus;
    Date revocationDate;

    public int getCertStatus() {
        return this.certStatus;
    }

    public Date getRevocationDate() {
    }

    public void setCertStatus(int v) {
    }

    public void setRevocationDate(Date date0) {
    }
}

