package org.bouncycastle.jce.provider;

import java.util.Date;

class CertStatus {
    public static final int UNDETERMINED;
    public static final int UNREVOKED;
    int certStatus;
    Date revocationDate;

    public int getCertStatus() {
    }

    public Date getRevocationDate() {
        return this.revocationDate;
    }

    public void setCertStatus(int v) {
    }

    public void setRevocationDate(Date date0) {
    }
}

