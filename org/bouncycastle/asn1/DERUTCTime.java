package org.bouncycastle.asn1;

import java.util.Date;

public class DERUTCTime extends ASN1UTCTime {
    public DERUTCTime(String s) {
        super(s);
    }

    public DERUTCTime(Date date0) {
    }

    DERUTCTime(byte[] arr_b) {
    }
}

