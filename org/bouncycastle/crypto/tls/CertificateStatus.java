package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.asn1.ocsp.OCSPResponse;

public class CertificateStatus {
    protected Object response;
    protected short statusType;

    public CertificateStatus(short v, Object object0) {
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    public OCSPResponse getOCSPResponse() {
    }

    public Object getResponse() {
        return this.response;
    }

    public short getStatusType() {
    }

    protected static boolean isCorrectType(short v, Object object0) {
    }

    public static CertificateStatus parse(InputStream inputStream0) throws IOException {
    }
}

