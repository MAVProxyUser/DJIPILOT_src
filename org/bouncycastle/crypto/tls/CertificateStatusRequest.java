package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class CertificateStatusRequest {
    protected Object request;
    protected short statusType;

    public CertificateStatusRequest(short v, Object object0) {
    }

    public void encode(OutputStream outputStream0) throws IOException {
        TlsUtils.writeUint8(this.statusType, outputStream0);
        if(this.statusType == 1) {
            ((OCSPStatusRequest)this.request).encode(outputStream0);
            return;
        }
        throw new TlsFatalAlert(80);
    }

    public OCSPStatusRequest getOCSPStatusRequest() {
    }

    public Object getRequest() {
    }

    public short getStatusType() {
    }

    protected static boolean isCorrectType(short v, Object object0) {
    }

    public static CertificateStatusRequest parse(InputStream inputStream0) throws IOException {
    }
}

