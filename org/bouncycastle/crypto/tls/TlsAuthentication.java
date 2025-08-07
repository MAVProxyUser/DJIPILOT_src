package org.bouncycastle.crypto.tls;

import java.io.IOException;

public interface TlsAuthentication {
    TlsCredentials getClientCredentials(CertificateRequest arg1) throws IOException;

    void notifyServerCertificate(Certificate arg1) throws IOException;
}

